package com.rxzh.data.manage.task;

import com.rxzh.data.api.juliang.JuliangService;
import com.xxl.job.core.handler.IJobHandler;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/24 14:09
 */
@Component
@Slf4j
public class JLQueryTokenJob extends IJobHandler {

    @Autowired
    private JuliangService juliangService;

    @XxlJob(value = "jLQueryTokenJobHandler")
    @Override
    public void execute() throws Exception {
        log.info("刷新token");
        juliangService.queryRefreshToken();
    }
}
