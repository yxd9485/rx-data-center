package com.rxzh.data.dto.honor;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/5/24 00:13
 */
@Data
public class HonorCustomerReportRes implements Serializable {

    private Integer code;
    private String message;
    private Integer totalCount;
    private Integer pageSize;
    private Integer pageIndex;
    private List<CustomerReportItem> data;

    @Data
    public static class CustomerReportItem implements Serializable {
        private String accountType;
        private String enterpriseName;
        private String advertiserId;
        private String remarkName;
        private String agencyEnterpriseName;
        private String agencyAdvertiserId;
        private Integer agencyAccountType;
        private String staticTime;
        private Long impressionCount;
        private Long clickCount;
        private Long cardPromotionDownCount;
        private Long cardPromotionCount;
        private Long tuneCount;
        private Long finishDownload;
        // 金额字段（微单位转为元，使用BigDecimal避免精度丢失）
        private BigDecimal adBilling;
        private BigDecimal cashCount;
        private BigDecimal virtualCount;
        private BigDecimal virtualAndCashCount;
    }
}
