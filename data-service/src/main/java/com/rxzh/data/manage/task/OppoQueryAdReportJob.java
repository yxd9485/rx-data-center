package com.rxzh.data.manage.task;

import com.rxzh.data.api.oppo.OppoService;
import com.rxzh.data.utils.JsonUtils;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.IJobHandler;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;


@Component
@Slf4j
public class OppoQueryAdReportJob extends IJobHandler {

    @Autowired
    private OppoService oppoService;

    @XxlJob(value = "oppoQueryAdReportJobHandler")
    @Override
    public void execute() throws Exception {
        log.info("oppo广告报表查询任务开始");
        String jobParam = XxlJobHelper.getJobParam();
        ExcelJob.ExcelJobParam param = JsonUtils.toObj(jobParam, ExcelJob.ExcelJobParam.class);
        // 默认值设置，如果没有传入参数
        int startDaysBefore = param != null && param.getStartDaysBefore() != null ? param.getStartDaysBefore() : 7;
        int endDaysBefore = param != null && param.getEndDaysBefore() != null ? param.getEndDaysBefore() : 2;

        // 确保开始日期比结束日期更早
        if (endDaysBefore > startDaysBefore) {
            log.warn("参数错误: endDaysBefore({})不能大于startDaysBefore({}), 将使用默认值", endDaysBefore, startDaysBefore);
            startDaysBefore = 5;
            endDaysBefore = 0;
        }
        // 计算具体的开始和结束日期
        LocalDate startTime = LocalDate.now().minusDays(startDaysBefore);
        LocalDate endTime = LocalDate.now().minusDays(endDaysBefore);

        log.info("查询日期范围: {} 至 {}", startTime, endTime);
        oppoService.queryAdReport(startTime, endTime);
    }
}
