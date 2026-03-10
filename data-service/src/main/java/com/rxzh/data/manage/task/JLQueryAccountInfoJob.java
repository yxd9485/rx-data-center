package com.rxzh.data.manage.task;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.rxzh.data.api.juliang.JuliangService;
import com.xxl.job.core.handler.IJobHandler;
import com.xxl.job.core.handler.annotation.XxlJob;

import lombok.extern.slf4j.Slf4j;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/25 09:50
 */
@Component
@Slf4j
public class JLQueryAccountInfoJob extends IJobHandler {

    @Autowired
    private JuliangService juliangService;

    @XxlJob(value = "jLQueryAccountInfoHandler")
    @Override
    public void execute() throws Exception {
        log.info("查询巨量账户信息");
        juliangService.queryAccountInfo();

    }
}
