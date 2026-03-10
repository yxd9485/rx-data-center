package com.rxzh.data.manage.task;

import com.rxzh.data.api.gudiantong.GdtDataService;
import com.xxl.job.core.handler.IJobHandler;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/28 11:30
 */
@Component
@Slf4j
public class GdtOrganizationAccountJob extends IJobHandler {

    @Autowired
    private GdtDataService gdtService;


    @XxlJob(value = "gdtOrganizationAccountHandler")
    @Override
    public void execute() throws Exception {
        log.info("获取广点通账户信息");
        gdtService.queryOrganizationAccount();
    }
}
