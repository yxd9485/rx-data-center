package com.rxzh.data.manage.controller;

import com.rxzh.data.api.vivo.VivoService;
import com.rxzh.data.dto.base.BaseResponse;
import com.rxzh.data.dto.vivo.CallBackReport;
import com.rxzh.data.manage.enums.DateEnum;
import com.rxzh.data.manage.exception.vivo.VivoApiException;
import com.rxzh.data.utils.JsonUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.UUID;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/21 23:36
 */
@RestController
@RequestMapping("/rx")
@Slf4j
public class VivoController {


    @Autowired
    private VivoService vivoService;

    @GetMapping("/vivo/authorize/callback")
    public void callAuthorize(@RequestParam(required = false, name = "code") String code,
            @RequestParam(required = false,name = "state") String state
            , HttpServletResponse response) {
        try {
            vivoService.queryOauthToken(code,state);
        } catch (Exception e) {
            log.info("授权异常->",e);
        }
        try {
            response.getWriter().write("success");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    @PostMapping("/vivo/callBackReport")
    public BaseResponse<?> callBackReport(@RequestBody CallBackReport callBackReport) {
        log.info("vivo广告报表回调数据请求->{}", JsonUtils.toJson(callBackReport));
        vivoService.callBackReport(DateEnum.Y_DAY.name());
        return new BaseResponse<>();
    }

    @GetMapping("/vivo/v2/authorize/callback")
    public String v2CallAuthorize(@RequestParam(required = false, name = "code") String code,
                              @RequestParam(required = false,name = "state") String state) {
        String requestId = UUID.randomUUID().toString();
        log.info("授权请求->code:{},state:{},request_id:{}",code,state,requestId);
        String msg = "success";
        try {
            vivoService.v2QueryOauthToken(code,state,requestId);
        } catch (VivoApiException vivoApiException){
            msg = vivoApiException.getMsg();
        } catch (Exception e) {
            log.error("授权异常->",e);
            msg = String.format("授权异常,请联系管理员,request_id:%s",requestId);
        }
        return msg;
    }
}
