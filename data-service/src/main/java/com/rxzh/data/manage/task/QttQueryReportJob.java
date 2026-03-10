package com.rxzh.data.manage.task;

import com.rxzh.data.api.qutoutiao.QutoutiaoDataService;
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
 * @date: 2025/2/11 14:32
 */
@Component
@Slf4j
public class QttQueryReportJob extends IJobHandler {

    @Autowired
    private QutoutiaoDataService qutoutiaoDataService;

    @XxlJob(value = "qttQueryReportJobHandler")
    @Override
    public void execute() throws Exception {
        qutoutiaoDataService.queryReport(DateEnum.Y_DAY.name());
    }
}
