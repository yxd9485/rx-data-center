package com.rxzh.data.manage.controller.jdtu;

import com.rxzh.data.dto.base.BaseResponse;
import com.rxzh.data.manage.service.jdtu.JdTakeoutService;
import com.rxzh.data.manage.util.converter.JdTakeoutConverter;
import com.rxzh.data.persist.dao.rx.data.model.JdTakeout;
import com.rxzh.data.manage.entity.vo.req.JdTakeoutReq;
import com.rxzh.data.utils.JsonUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@RestController
@RequestMapping("/rx")
@Validated // 开启参数校验
@Slf4j
@RequiredArgsConstructor
public class JdTakeoutController {

    private final JdTakeoutService jdTakeoutService;

    /**
     * 插入或更新记录（根据 contact_info + contact_type 判断）
     * 获取原始请求，打印日志后再做后续逻辑，防止报错导致无法排查
     */
    @PostMapping("/jd/takeout")
    public ResponseEntity<BaseResponse<Void>> saveOrUpdate(HttpServletRequest request) {
        String requestBodyStr = null;
        //生成request_id
        UUID requestId = UUID.randomUUID();
        try {
            //在方法里转string再转json的目的是防止出异常不好追踪
            requestBodyStr = StreamUtils.copyToString(request.getInputStream(), StandardCharsets.UTF_8);
        } catch (Exception e) {
            log.error("saveOrUpdate error,requestId:{} body:{}", requestBodyStr, requestId, e);
            return ResponseEntity.status(200).body(new BaseResponse<>(5001,"操作失败"));
        };
        if (log.isDebugEnabled()) {
            log.debug("saveOrUpdate requestId:{} req:{}", requestId, requestBodyStr);
        }
        // 将 map 转换为 vo 对象
        JdTakeoutReq jdTakeoutReq = JsonUtils.toObj(requestBodyStr, JdTakeoutReq.class);
        if (Objects.isNull(jdTakeoutReq)){
            return ResponseEntity.status(200).body(new BaseResponse<>(5001,"操作失败"));
        }
        //校验验证码
        if (!jdTakeoutService.checkSms(jdTakeoutReq.getContactInfo(), jdTakeoutReq.getCaptcha())){
            return ResponseEntity.status(200).body(new BaseResponse<>(5002,"验证码不正确"));
        }
        //vo 转 po
        JdTakeout jdTakeout = JdTakeoutConverter.INSTANCE.voToPo(jdTakeoutReq);
        jdTakeout.setRegisterTime(LocalDateTime.now());
        //todo requestId落库
        boolean success = jdTakeoutService.saveOrUpdateByContact(jdTakeout);
        if (success) {
            return ResponseEntity.ok(new BaseResponse<>(200,"成功")); // 200 OK
        } else {
            return ResponseEntity.status(200).body(new BaseResponse<>(5001,"操作失败"));
        }
    }

    /**
     * 插入或更新记录（根据 contact_info + contact_type 判断）
     * 获取原始请求，打印日志后再做后续逻辑，防止报错导致无法排查
     */
    @PostMapping("/jd/takeout/sms")
    public ResponseEntity<BaseResponse<Void>> sms(HttpServletRequest request) {
        String requestBodyStr = null;
        try {
            //在方法里转string再转json的目的是防止出异常不好追踪
            requestBodyStr = StreamUtils.copyToString(request.getInputStream(), StandardCharsets.UTF_8);
        } catch (Exception e) {
            log.error("sms error, body:{}", requestBodyStr, e);
            return ResponseEntity.status(200).body(new BaseResponse<>(5001,"操作失败"));
        };
        if (log.isDebugEnabled()) {
            log.debug("sms req:{}", requestBodyStr);
        }
        // 将 map 转换为 vo 对象
        JdTakeoutReq jdTakeoutReq = JsonUtils.toObj(requestBodyStr, JdTakeoutReq.class);
        if (Objects.isNull(jdTakeoutReq)){
            return ResponseEntity.status(200).body(new BaseResponse<>(5001,"操作失败"));
        }
        //todo requestId落库
        
        return  ResponseEntity.ok(jdTakeoutService.sendSms(jdTakeoutReq));
    }

}