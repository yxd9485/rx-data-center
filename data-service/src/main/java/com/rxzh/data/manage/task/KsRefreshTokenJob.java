package com.rxzh.data.manage.task;

import com.rxzh.data.api.kuaishou.KuaiShouService;
import com.xxl.job.core.handler.IJobHandler;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/10 16:38
 */
@Component
@Slf4j
public class KsRefreshTokenJob extends IJobHandler {

    @Autowired
    private KuaiShouService kuaiShouService;


    @XxlJob(value = "ksRefreshTokenJobHandler")
    @Override
    public void execute() throws Exception {
        kuaiShouService.queryRefreshToken();

    }
}
