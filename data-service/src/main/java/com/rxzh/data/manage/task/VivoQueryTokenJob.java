package com.rxzh.data.manage.task;

import com.rxzh.data.dto.vivo.VivoTokenReq;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.rxzh.data.api.vivo.VivoService;
import com.xxl.job.core.handler.IJobHandler;
import com.xxl.job.core.handler.annotation.XxlJob;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/17 18:25
 */
@Component
@Slf4j
public class VivoQueryTokenJob extends IJobHandler {

    @Autowired
    private VivoService vivoService;

    @XxlJob(value = "vivoQueryTokenJobJobHandler")
    @Override
    public void execute() throws Exception {
        log.info("获取vivo token开始");
        vivoService.queryToken(new VivoTokenReq());


    }
}
