package com.rxzh.data.manage.controller;

import com.rxzh.data.api.kuaishou.KuaiShouService;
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
 * @date: 2025/2/17 09:48
 */
@RestController
@RequestMapping("/rx")
public class KuaiShouController {

    @Autowired
    private KuaiShouService kuaiShouService;


    @GetMapping(value = "/ks/oauth2/callback")
    public void ksOauth2Callback(@RequestParam(required = false, name = "auth_code") String authCode,
                                 HttpServletResponse response) {
        kuaiShouService.queryAuthToken(authCode, response);
    }


}
