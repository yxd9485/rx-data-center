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
 * @date: 2025/2/18 16:49
 */
@Component
@Slf4j
public class VivoOneAdvertiser extends IJobHandler {
    @Autowired
    private VivoService vivoService;

    @XxlJob(value = "vivoOneAdvertiserJobHandler")
    @Override
    public void execute() throws Exception {
        log.info("查询一类账户信息及广告主信息同时入库");
        vivoService.queryOneAdvertiser();
    }
}
