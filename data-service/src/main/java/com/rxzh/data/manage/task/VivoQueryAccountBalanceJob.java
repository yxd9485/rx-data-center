package com.rxzh.data.manage.task;

import com.rxzh.data.api.vivo.VivoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.xxl.job.core.handler.IJobHandler;
import com.xxl.job.core.handler.annotation.XxlJob;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/18 18:01
 */
@Component
@Slf4j
public class VivoQueryAccountBalanceJob extends IJobHandler {

    @Autowired
    private VivoService vivoService;

    @XxlJob(value = "vivoAccountBalanceJobHandler")
    @Override
    public void execute() throws Exception {
        log.info("查询账户下广告主金额");
        vivoService.queryAccountBalance();

    }
}
