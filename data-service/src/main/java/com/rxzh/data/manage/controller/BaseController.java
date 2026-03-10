package com.rxzh.data.manage.controller;

import com.rxzh.data.api.base.BaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/19 13:24
 */
@RestController
@RequestMapping("/rx")
public class BaseController {

    @Autowired
    private BaseService baseService;

    /**
     * 查询媒体数据
     * @param response
     */
    @GetMapping("/mediaStatistics")
    public void mediaStatistics(HttpServletRequest request, HttpServletResponse response) {
        try {
            baseService.mediaStatistics();
            response.getWriter().write("success");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
