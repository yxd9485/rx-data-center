package com.rxzh.data.manage.task;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.rxzh.data.api.vivo.VivoService;
import com.rxzh.data.dto.vivo.VivoQueryFoundsReq;
import com.rxzh.data.utils.DateUtils;
import com.xxl.job.core.handler.IJobHandler;
import com.xxl.job.core.handler.annotation.XxlJob;

import lombok.extern.slf4j.Slf4j;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/19 14:31
 */
@Component
@Slf4j
public class VivoQueryFoundsJob extends IJobHandler {

    @Autowired
    private VivoService vivoService;

    @XxlJob(value = "vivoQueryFoundsJobHandler")
    @Override
    public void execute() throws Exception {
        log.info("账户流水");
        String previousDateStr = DateUtils.getPreviousDateStr(1, "yyyy-MM-dd");
        VivoQueryFoundsReq vivoQueryFoundsReq = new VivoQueryFoundsReq();
        vivoQueryFoundsReq.setStartDate(previousDateStr);
        vivoQueryFoundsReq.setEndDate(previousDateStr);
        vivoService.queryPageFinance(vivoQueryFoundsReq);
    }
}
