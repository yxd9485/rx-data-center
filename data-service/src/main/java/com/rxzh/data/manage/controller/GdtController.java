package com.rxzh.data.manage.controller;

import com.rxzh.data.api.gudiantong.GdtDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * description: 广点通<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/14 09:14
 */
@RestController
@RequestMapping("/rx")
public class GdtController {

    @Autowired
    private GdtDataService gdtService;

    @GetMapping("/gdt/oauth2/callback")
    public void gdtOauth2Callback(@RequestParam(required = false, name = "authorization_code") String authorizationCode,
                                  @RequestParam(required = false, name = "state") String state,
        HttpServletResponse response) {
        try {
            gdtService.queryAuthorizationCode(authorizationCode);
            response.getWriter().write("success");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

}
