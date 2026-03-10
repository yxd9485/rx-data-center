package com.rxzh.data.manage.service.jdtu.impl;

import cn.hutool.core.lang.Snowflake;
import cn.hutool.core.util.IdUtil;
import com.aliyun.sdk.service.dysmsapi20170525.models.SendSmsResponse;
import com.aliyun.sdk.service.dysmsapi20170525.models.SendSmsResponseBody;
import com.rxzh.data.dto.base.BaseResponse;
import com.rxzh.data.manage.cache.JdTakeoutRedisKeyPrefix;
import com.rxzh.data.manage.config.sms.JdTakeoutSmsProp;
import com.rxzh.data.manage.entity.vo.req.JdTakeoutReq;
import com.rxzh.data.manage.service.jdtu.JdTakeoutService;
import com.rxzh.data.manage.util.converter.JdTakeoutSmsConverter;
import com.rxzh.data.manage.util.sms.aliyun.AliYunSmsProvider;
import com.rxzh.data.persist.dao.rx.data.mapper.JdTakeoutMapper;
import com.rxzh.data.persist.dao.rx.data.mapper.JdTakeoutSmsMapper;
import com.rxzh.data.persist.dao.rx.data.model.JdTakeout;
import com.rxzh.data.persist.dao.rx.data.model.JdTakeoutExample;
import com.rxzh.data.persist.dao.rx.data.model.JdTakeoutSms;
import com.rxzh.data.utils.JsonUtils;
import com.rxzh.data.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

@Slf4j
@Service
@RequiredArgsConstructor
public class JdTakeoutServiceImpl implements JdTakeoutService {

    private final JdTakeoutMapper jdTakeoutMapper;

    private final AliYunSmsProvider aliYunSmsProvider;

    private final JdTakeoutSmsProp jdTakeoutSmsProp;

    private final StringRedisTemplate jdTakeOutStringRedisTemplate;

    private final JdTakeoutSmsMapper jdTakeoutSmsMapper;

    private static final Snowflake SNOWFLAKE_ID_GENERATOR = IdUtil.getSnowflake(1, 1);


    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean saveOrUpdateByContact(JdTakeout entity) {
        //清除验证码
        jdTakeOutStringRedisTemplate.delete(getCodeKey(entity.getContactInfo()));
        // 根据 contact_info 和 contact_type 查询是否存在相同记录
        JdTakeoutExample example = new JdTakeoutExample();
        example.createCriteria()
                .andContactInfoEqualTo(entity.getContactInfo())
                .andContactTypeEqualTo(entity.getContactType());
        List<JdTakeout> jdTakeoutList = jdTakeoutMapper.selectByExample(example);
        if (!jdTakeoutList.isEmpty()) {
            // 已存在，更新字段
            entity.setId(jdTakeoutList.get(0).getId()); // 设置 ID
            return jdTakeoutMapper.updateByPrimaryKeySelective(entity) > 0;
        } else {
            // 不存在，插入新记录
            entity.setId(SNOWFLAKE_ID_GENERATOR.nextId());
            return jdTakeoutMapper.insertSelective(entity) > 0;
        }
    }

    private static final Pattern PHONE_NUMBER_PATTERN = Pattern.compile("^(1[3-9]\\d{9})$");

    @Override
    public boolean checkSms(String contactInfo, String captcha) {
        if (StringUtils.isBlank(contactInfo) || StringUtils.isBlank(captcha)) {
            return false;
        }
        if (!PHONE_NUMBER_PATTERN.matcher(contactInfo).matches()) {
            return false;
        }
        contactInfo = contactInfo.trim();
        String code = jdTakeOutStringRedisTemplate.opsForValue()
                .get(String.join(":", JdTakeoutRedisKeyPrefix.SMS_CODE, contactInfo));
        if (StringUtils.isNotBlank(code) && Objects.equals(code, captcha)) {
            return true;
        }
        return false;
    }

    @Override
    public BaseResponse<Void> sendSms(JdTakeoutReq req) {
        if (StringUtils.isBlank(req.getContactInfo())) {
            return new BaseResponse<>(4101, "手机号格式不正确");
        }
        String contractInfo = req.getContactInfo().trim();
        if (!PHONE_NUMBER_PATTERN.matcher(contractInfo).matches()) {
            return new BaseResponse<>(4101, "手机号格式不正确");
        }
        //每个手机号每分钟只能发送一次，所以这个锁如果异常了才需要释放，发送成功不要释放
        Boolean success = jdTakeOutStringRedisTemplate.opsForValue()
                .setIfAbsent(getLockKey(contractInfo), "1", jdTakeoutSmsProp.getSendInterval(), TimeUnit.SECONDS);
        if (Objects.isNull(success) ||  !success) {
            return new BaseResponse<>(4102, "发送过于频繁，请稍后再试");
        }
        //随机六位数
        String code = "" + ThreadLocalRandom.current().nextInt(100_000, 1_000_000);
        jdTakeOutStringRedisTemplate.opsForValue().set(
                getCodeKey(contractInfo), code, jdTakeoutSmsProp.getCodeExpire(), TimeUnit.SECONDS);
        try {
            SendSmsResponse sendSmsResponse = aliYunSmsProvider.sendSms(
                    contractInfo,
                    jdTakeoutSmsProp.getSignName(),
                    jdTakeoutSmsProp.getTemplateCode(),
                    "{\"code\": \"" + code + "\"}"
            );

            if (log.isDebugEnabled()) {
                log.debug("京东外卖向手机号[{}]发送短信验证码[{}],响应结果:{}", req, code, JsonUtils.toJson(sendSmsResponse));
            }
            SendSmsResponseBody body = sendSmsResponse.getBody();
            if (Objects.isNull(body) || Objects.isNull(body.getCode()) || !Objects.equals(body.getCode(), "OK")){
                log.error("手机号[{}]验证码发送失败，响应：{}", req, JsonUtils.toJson(sendSmsResponse));
                jdTakeOutStringRedisTemplate.delete(getLockKey(contractInfo));
                return new BaseResponse<>(4107, "验证码发送失败");
            }
            //入库
            JdTakeoutSms jdTakeoutSms = JdTakeoutSmsConverter.INSTANCE.voToPo(req);
            jdTakeoutSms.setCaptcha(code);
            jdTakeoutSms.setSendTime(LocalDateTime.now());
            jdTakeoutSmsMapper.insertSelective(jdTakeoutSms);
            return new BaseResponse<>(200, "验证码发送成功");
        } catch (Exception e) {
            log.error("手机号[{}]验证码发送异常", req, e);
            //如果发送不成功，会清除发送间隔限制，如果不想去掉就删除这行代码
            jdTakeOutStringRedisTemplate.delete(getLockKey(contractInfo));
            return new BaseResponse<>(4104, "验证码发送异常");
        }
    }

    private static @NotNull String getCodeKey(String contactInfo) {
        return String.join(":", JdTakeoutRedisKeyPrefix.SMS_CODE, contactInfo);
    }

    private static @NotNull String getLockKey(String contactInfo) {
        return String.join(":", JdTakeoutRedisKeyPrefix.SMS_LOCK, contactInfo);
    }

}