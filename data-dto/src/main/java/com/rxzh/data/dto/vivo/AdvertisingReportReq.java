package com.rxzh.data.dto.vivo;

import java.io.Serializable;

import lombok.Data;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/21 23:50
 */
@Data
public class AdvertisingReportReq implements Serializable {
    // 统计开始时间
    private String startDate;

    // 统计结束时间
    private String endDate;

    // 第一页不传，需要向下分页时，由上一页返回结果中获取lastId
    private String lastId;

    // 页面大小，最大不得超过200
    private Integer pageSize;

    // 汇总方式:DAY(按天汇总),HOUR(按小时汇总),SUMMARY(汇总)
    private String summaryType;

    // 层级:ACCOUNT(账户层级),CAMPAIGN(计划层级),GROUP(广告组层级),ADVERTISEMENT(广告层级),CREATIVE(创意层级，默认层级)
    private String level = "CREATIVE";
}
