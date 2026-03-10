package com.rxzh.data.manage.task;

import com.rxzh.data.api.honor.HonorService;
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
 * @date: 2025/5/24 22:26
 */
@Component
@Slf4j
public class HonorReportJob extends IJobHandler {

    @Autowired
    private HonorService honorService;

    @XxlJob(value = "honorReportJob")
    @Override
    public void execute() throws Exception {
        honorService.queryReport(DateEnum.Y_DAY.name());
    }
}
