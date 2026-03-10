package com.rxzh.data.manage.task;

import com.xxl.job.core.handler.annotation.XxlJob;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.rxzh.data.api.gudiantong.GdtDataService;
import com.xxl.job.core.handler.IJobHandler;

import lombok.extern.slf4j.Slf4j;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/14 19:28
 */
@Component
@Slf4j
public class GdtTokenJob extends IJobHandler {

    @Autowired
    private GdtDataService gdtService;


    @XxlJob(value = "gdtTokenJobHandler")
    @Override
    public void execute() throws Exception {
        log.info("广点通请求刷新token");
        gdtService.queryToken();
    }
}
