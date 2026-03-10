package com.rxzh.data.manage.task;

import com.rxzh.data.api.honor.HonorService;
import com.xxl.job.core.handler.IJobHandler;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/5/23 18:20
 */
@Component
@Slf4j
public class HonorTokenTaskJob extends IJobHandler {

    @Autowired
    private HonorService honorService;

    @XxlJob(value = "honorTokenTaskJob")
    @Override
    public void execute() throws Exception {
        log.info("获取荣耀的token");
        honorService.queryToken();

    }
}
