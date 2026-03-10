package com.rxzh.data.manage.task;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.rxzh.data.api.qutoutiao.QutoutiaoDataService;
import com.xxl.job.core.handler.IJobHandler;
import com.xxl.job.core.handler.annotation.XxlJob;

import lombok.extern.slf4j.Slf4j;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/11 12:47
 */
@Component
@Slf4j
public class QttAccountInfoJob extends IJobHandler {

    @Autowired
    private QutoutiaoDataService qutoutiaoService;

    @XxlJob(value = "qttAccountInfoJobHandler")
    @Override
    public void execute() throws Exception {
        log.info("查询账户信息");
        qutoutiaoService.queryAccountInfo();
    }
}
