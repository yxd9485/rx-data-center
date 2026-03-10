package com.rxzh.data.manage.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/4/17 16:54
 */
@RestController
@RequestMapping("/rx")
public class UcController {

    @RequestMapping(value = "/uc/oauth2/callback")
    public void ksOauth2Callback(HttpServletRequest request, HttpServletResponse response) {
        try {
            response.getWriter().write("success");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
