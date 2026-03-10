package com.rxzh.data.manage.task;

import com.rxzh.data.api.vivo.VivoService;
import com.rxzh.data.dto.vivo.VivoQueryTransfersReq;
import com.rxzh.data.utils.DateUtils;
import com.xxl.job.core.handler.IJobHandler;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/21 19:26
 */
@Component
@Slf4j
public class VivoQueryTwoPageFinance extends IJobHandler {
    @Autowired
    private VivoService vivoService;


    @XxlJob(value = "vivoTwoPageFinanceJobHandler")
    @Override
    public void execute() throws Exception {
        log.info("二代账户流水");
        String previousDateStr = DateUtils.getPreviousDateStr(1, "yyyy-MM-dd");
        VivoQueryTransfersReq vivoQueryTransfersReq = new VivoQueryTransfersReq();
        vivoQueryTransfersReq.setStartDate(previousDateStr);
        vivoQueryTransfersReq.setEndDate(previousDateStr);
        vivoService.queryTwoPageFinance(vivoQueryTransfersReq);

    }
}
