package com.rxzh.data.manage.controller;

import com.rxzh.data.api.jd.JdService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * description: 京东授权<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/5/28 10:35
 */
@RestController
@RequestMapping("/rx")
public class JdController {


    @Autowired
    private JdService jdService;

    /**
     * 京东授权
     * @param response
     */
    @GetMapping("/jd/oauth2/callback")
    public void jdOauth2Callback(@RequestParam("code") String code,@RequestParam("state") String state, HttpServletResponse response
    ) {
        try {
            jdService.queryToken(code,state);
            response.getWriter().write("success");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
