package com.rxzh.data.manage.task;

import com.rxzh.data.api.vivo.VivoService;
import com.rxzh.data.manage.enums.DateEnum;
import com.xxl.job.core.handler.IJobHandler;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/5/25 13:55
 */
@Component
@Slf4j
public class VivoReportJob extends IJobHandler {

    @Autowired
    private VivoService vivoService;


    @XxlJob(value = "vivoReportJob")
    @Override
    public void execute() throws Exception {
        vivoService.callBackReport(DateEnum.Y_DAY.name());
    }
}
