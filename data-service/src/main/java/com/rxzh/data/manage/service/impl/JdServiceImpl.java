package com.rxzh.data.manage.service.impl;

import com.rxzh.data.api.jd.JdService;
import com.rxzh.data.dto.jd.JdTokenRes;
import com.rxzh.data.manage.config.NacosConfigConfiguration;
import com.rxzh.data.manage.enums.ProductEnum;
import com.rxzh.data.manage.http.HttpInvoke;
import com.rxzh.data.persist.dao.rx.data.model.ThirdTokenConfig;
import com.rxzh.data.persist.service.ThirdTokenConfigPersistService;
import com.rxzh.data.utils.JsonUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/5/28 10:56
 */
@Service
@Slf4j
public class JdServiceImpl implements JdService {

    @Autowired
    private HttpInvoke httpInvoke;

    @Autowired
    private ThirdTokenConfigPersistService thirdTokenConfigPersistService;

    @Autowired
    private NacosConfigConfiguration nacosConfigConfiguration;


    @Override
    public void queryToken(String code,String state) {
        log.info("获取token");
        ThirdTokenConfig thirdTokenConfig = thirdTokenConfigPersistService.selectByAccountId(ProductEnum.JD.name(), state);
        if (ObjectUtils.isEmpty(thirdTokenConfig)) {
            return;
        }
        Map<String, Object> map = new HashMap<>();
        map.put("app_key",thirdTokenConfig.getClientId());
        map.put("app_secret",thirdTokenConfig.getToken());
        map.put("grant_type","authorization_code");
        map.put("code",code);
        String res = httpInvoke.getStr(nacosConfigConfiguration.getJdAccessTokenUrl(), null, map);
        JdTokenRes objSnake = JsonUtils.toObjSnake(res, JdTokenRes.class);
        if (ObjectUtils.isEmpty(objSnake)) {
            return;
        }
        thirdTokenConfig.setAccessToken(objSnake.getAccessToken());
        thirdTokenConfig.setRefreshToken(objSnake.getRefreshToken());
        thirdTokenConfig.setTokenType(objSnake.getTokenType());
        thirdTokenConfig.setAccountRole(objSnake.getUid());
        thirdTokenConfig.setExpiresIn(objSnake.getExpiresIn()+"");
        thirdTokenConfig.setUpdateTime(LocalDateTime.now());
        thirdTokenConfigPersistService.updateByPrimaryKeySelective(thirdTokenConfig);
    }

    @Override
    public void queryRefreshToken() {
        log.info("刷新token");
        List<ThirdTokenConfig> thirdTokenConfigs = thirdTokenConfigPersistService.selectByExample(ProductEnum.JD.name());
        if (CollectionUtils.isEmpty(thirdTokenConfigs)) {
            return;
        }
        for (ThirdTokenConfig thirdTokenConfig: thirdTokenConfigs) {
            Map<String, Object> map = new HashMap<>();
            map.put("app_key",thirdTokenConfig.getClientId());
            map.put("app_secret",thirdTokenConfig.getToken());
            map.put("grant_type","refresh_token");
            map.put("refresh_token",thirdTokenConfig.getRefreshToken());
            String res = httpInvoke.getStr(nacosConfigConfiguration.getJdRefreshTokenUrl(), null, map);
            JdTokenRes objSnake = JsonUtils.toObjSnake(res, JdTokenRes.class);
            if (ObjectUtils.isEmpty(objSnake)) {
                continue;
            }
            thirdTokenConfig.setAccessToken(objSnake.getAccessToken());
            thirdTokenConfig.setRefreshToken(objSnake.getRefreshToken());
            thirdTokenConfig.setUpdateTime(LocalDateTime.now());
            thirdTokenConfigPersistService.updateByPrimaryKeySelective(thirdTokenConfig);
        }

    }
}
