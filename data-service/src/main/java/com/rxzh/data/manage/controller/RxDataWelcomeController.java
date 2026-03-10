package com.rxzh.data.manage.controller;

import com.rxzh.data.api.base.ExcelService;
import com.rxzh.data.api.honor.HonorService;
import com.rxzh.data.api.kuaishou.KuaiShouService;
import com.rxzh.data.dto.base.BaseResponse;
import com.rxzh.data.manage.enums.CanlTypeEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * description: 测试接口<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/1/23 00:32
 */
@RestController
@RequestMapping("/rx/welcome")
public class RxDataWelcomeController {


    @Autowired
    private HonorService honorService;

    @Autowired
    private ExcelService excelService;

    @Autowired
    private KuaiShouService kuaiShouService;




    @GetMapping("/test")
    public BaseResponse<?> test2() {
      //  honorService.queryReport(DateEnum.Y_DAY.name());
        excelService.queryProportion(CanlTypeEnum.KS.getValue());
      //  kuaiShouService.queryReport(DateEnum.Y_DAY.name());
        return new BaseResponse<>();
    }

}
