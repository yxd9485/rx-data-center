package com.rxzh.data.manage.controller;

import com.rxzh.data.api.baidu.BaiduService;
import com.rxzh.data.dto.baidu.AuthCodeReq;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/28 14:57
 */
@RestController
@RequestMapping("/rx")
public class BaiDuController {

    @Autowired
    private BaiduService baiduService;

    @GetMapping("/bd/oauth2/callback")
    public void bdOauth2Callback(@RequestParam(required = false, name = "appId") String appId,
                                  @RequestParam(required = false, name = "authCode") String authCode,
                                  @RequestParam(required = false, name = "signature") String signature,
                                  @RequestParam(required = false, name = "state") String state,
                                  @RequestParam(required = false, name = "timestamp") String timestamp,
                                  @RequestParam(required = false, name = "userId") Long userId,
                                  HttpServletResponse response) {
        AuthCodeReq authCodeReq = new AuthCodeReq();
        authCodeReq.setAppId(appId);
        authCodeReq.setAuthCode(authCode);
        authCodeReq.setSignature(signature);
        authCodeReq.setState(state);
        authCodeReq.setTimestamp(timestamp);
        authCodeReq.setUserId(userId);
        baiduService.queryAuthCode(authCodeReq, response);
    }
}
