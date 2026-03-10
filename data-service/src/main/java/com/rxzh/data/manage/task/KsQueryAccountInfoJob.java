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
 * @date: 2025/3/10 19:33
 */
@Component
@Slf4j
public class KsQueryAccountInfoJob extends IJobHandler {

    @Autowired
    private KuaiShouService kuaiShouService;

    @XxlJob(value = "ksQueryAccountInfoJobHandler")
    @Override
    public void execute() throws Exception {
        log.info("查询快手账户信息");
        kuaiShouService.queryAccountInfo();
    }
}
