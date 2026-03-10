package com.rxzh.data.manage.controller;

import com.rxzh.data.api.base.ExcelService;
import com.rxzh.data.dto.base.ExcelReq;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/6 11:42
 */
@RestController
@RequestMapping("/rx")
public class ExcelController {

    @Autowired
    private ExcelService excelService;


    /**
     * 处理excel
     */
    @PostMapping("/excel")
    public void excel(@RequestBody ExcelReq excelReq, HttpServletResponse response) {
        try {
            excelService.doExcel(excelReq);
            response.getWriter().write("success");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


}
