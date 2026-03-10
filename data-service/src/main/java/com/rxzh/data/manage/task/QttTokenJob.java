package com.rxzh.data.manage.task;

import com.rxzh.data.api.qutoutiao.QutoutiaoDataService;
import com.xxl.job.core.handler.IJobHandler;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/6 16:27
 */
@Component
@Slf4j
public class QttTokenJob extends IJobHandler {

    @Autowired
    private QutoutiaoDataService qutoutiaoService;

    @XxlJob(value = "qttTokenJobHandler")
    @Override
    public void execute() throws Exception {
        log.info("刷新token");
        qutoutiaoService.queryToken();
    }
}
