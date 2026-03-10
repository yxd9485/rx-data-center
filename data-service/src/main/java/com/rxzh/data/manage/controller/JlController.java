package com.rxzh.data.manage.controller;

import com.rxzh.data.api.juliang.JuliangService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * description: 聚量传媒<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/11 15:20
 */
@RestController
@RequestMapping("/rx")
public class JlController {


    @Autowired
    private JuliangService juliangService;


    @GetMapping("/jl/oauth2/callback")
    public void jlOauth2Callback(@RequestParam(required = false, name = "uid") String uid,
        @RequestParam(required = false, name = "app_id") String appId,
        @RequestParam(required = false, name = "material_auth_status") String materialAuthStatus,
        @RequestParam(required = false, name = "state") String state,
        @RequestParam(required = false, name = "auth_code") String authCode, HttpServletResponse response

    ) {
        try {
            juliangService.callBackAuthCode(uid,appId,materialAuthStatus,state,authCode);
            response.getWriter().write("success");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

}
