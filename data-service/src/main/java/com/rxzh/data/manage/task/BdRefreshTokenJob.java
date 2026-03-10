package com.rxzh.data.manage.task;

import com.rxzh.data.api.baidu.BaiduService;
import com.xxl.job.core.handler.IJobHandler;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/10 14:11
 */
@Component
@Slf4j
public class BdRefreshTokenJob extends IJobHandler {

    @Autowired
    private BaiduService baiduService;

    @XxlJob(value = "bdRefreshTokenJobHandler")
    @Override
    public void execute() throws Exception {
        log.info("刷新token");
        baiduService.queryRefreshToken();
    }
}
