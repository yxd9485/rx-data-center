package com.rxzh.data.manage.task;

import com.rxzh.data.api.juliang.JuliangService;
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
 * @date: 2025/2/25 18:06
 */
@Component
@Slf4j
public class JlQueryAdvertiserReportJob extends IJobHandler {

    @Autowired
    private JuliangService juliangService;

    @XxlJob(value = "jlQueryAdvertiserReportHandler")
    @Override
    public void execute() throws Exception {
        log.info("获取巨量数据报表");
        juliangService.queryAdvertiserReport(DateEnum.Y_DAY.name());
    }
}
