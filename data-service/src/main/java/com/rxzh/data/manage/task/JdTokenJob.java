package com.rxzh.data.manage.task;

import com.rxzh.data.api.jd.JdService;
import com.xxl.job.core.handler.IJobHandler;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/5/28 13:02
 */
@Component
@Slf4j
public class JdTokenJob extends IJobHandler {

    @Autowired
    private JdService jdService;

    @XxlJob(value = "jdTokenJob")
    @Override
    public void execute() throws Exception {
        jdService.queryRefreshToken();
    }
}
