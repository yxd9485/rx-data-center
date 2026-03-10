package com.rxzh.data.manage.task;

import com.rxzh.data.api.gudiantong.GdtDataService;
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
 * @date: 2025/3/5 14:21
 */
@Component
@Slf4j
public class GdtQueryDailyReportsJob extends IJobHandler {

    @Autowired
    private GdtDataService gdtDataService;


    @XxlJob(value = "gdtQueryDailyReportJobHandler")
    @Override
    public void execute() throws Exception {
        gdtDataService.queryDailyReports(DateEnum.Y_DAY.name());
    }
}
