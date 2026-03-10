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
 * @date: 2025/5/23 22:39
 */
@Component
@Slf4j
public class HonorCustomerJob extends IJobHandler {

    @Autowired
    private HonorService honorService;

    @XxlJob(value = "honorCustomerJob")
    @Override
    public void execute() throws Exception {
        log.info("获取二代账户下的子客");
        honorService.queryCustomer();
    }
}
