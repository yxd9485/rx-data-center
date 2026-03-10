package com.rxzh.data.manage.task;

import com.rxzh.data.api.kuaishou.KuaiShouService;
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
 * @date: 2025/3/11 15:36
 */
@Component
@Slf4j
public class KsQueryReportJob extends IJobHandler {

    @Autowired
    private KuaiShouService kuaiShouService;

    @XxlJob(value = "ksQueryReportJobHandler")
    @Override
    public void execute() throws Exception {
        kuaiShouService.queryReport(DateEnum.Y_DAY.name());
    }
}
