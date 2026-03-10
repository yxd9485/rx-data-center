package com.rxzh.data.manage.task;

import com.rxzh.data.api.base.ExcelService;
import com.rxzh.data.manage.enums.CanlTypeEnum;
import com.rxzh.data.utils.JsonUtils;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.IJobHandler;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * 由于部分媒体账号拉取数据存在拉取失败的情况（接口异常、频控），以及数据更新不及时，
 * 这个任务会兜底查询前几天的消耗数据
 */
@Component
@Slf4j
public class ExcelJob extends IJobHandler {

    @Autowired
    private ExcelService excelService;

    /**
     * 如果运营3号上传2号的数据，媒体job在2号拉失败，3号拉失败，4号拉成功，那5号的job才会对2号的数据修复
     * @throws Exception
     */
    @XxlJob(value = "excelJobHandler")
    @Override
    public void execute() throws Exception {
        log.info("消耗数据定时任务");
        String jobParam = XxlJobHelper.getJobParam();
        ExcelJobParam param = JsonUtils.toObj(jobParam, ExcelJobParam.class);
        // 默认值设置，如果没有传入参数
        int startDaysBefore = param != null && param.getStartDaysBefore() != null ? param.getStartDaysBefore() : 7;
        int endDaysBefore = param != null && param.getEndDaysBefore() != null ? param.getEndDaysBefore() : 2;

        // 确保开始日期比结束日期更早
        if (endDaysBefore > startDaysBefore) {
            log.warn("参数错误: endDaysBefore({})不能大于startDaysBefore({}), 将使用默认值", endDaysBefore, startDaysBefore);
            startDaysBefore = 7;
            endDaysBefore = 2;
        }
        // 计算具体的开始和结束日期
        String startTime = LocalDate.now().minusDays(startDaysBefore).format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        String endTime = LocalDate.now().minusDays(endDaysBefore).format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        log.info("查询日期范围: {} 至 {}", startTime, endTime);

        // 获取渠道类型
        if (param != null && StringUtils.isNotBlank(param.getCanlType())) {
            // 如果指定了渠道类型，只查询该渠道
            excelService.queryAdvProportion(param.getCanlType(), startTime, endTime);
        } else {
            // 否则查询所有渠道
            CanlTypeEnum[] canlTypeEnums = CanlTypeEnum.values();
            for (CanlTypeEnum canlType : canlTypeEnums) {
                excelService.queryAdvProportion(canlType.getValue(), startTime, endTime);
            }
        }

    }

    @Data
    static class ExcelJobParam {
        /**
         * 渠道类型，为空则查询所有渠道
         */
        private String canlType;

        /**
         * 查询开始天数（前n天），例如: 7表示从7天前开始
         */
        private Integer startDaysBefore;

        /**
         * 查询结束天数（前m天），例如: 1表示到1天前结束
         */
        private Integer endDaysBefore;

    }
}
