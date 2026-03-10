package com.rxzh.data.manage.task;

import com.rxzh.data.api.vivo.VivoService;
import com.xxl.job.core.handler.IJobHandler;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/18 14:29
 */
@Component
@Slf4j
public class VivoQueryAdvertiser extends IJobHandler {

    @Autowired
    private VivoService vivoService;

    @XxlJob(value = "vivoQueryAdvertiserJobHandler")
    @Override
    public void execute() throws Exception {
        log.info("查询二代账户信息");
        vivoService.queryAdvertiser();

    }
}
