package com.rxzh.data.dto.guangdiantong;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/5 11:01
 */
@Data
public class GdtDailyReportsRes implements Serializable {
    private int code;
    private String message;
    private String messageCn;
    private ReportDataItem data;

    @Data
    public static class ReportDataItem {
        private List<ReportRecord> list;
        private DailyPageInfo pageInfo;
    }

    @Data
    public static class ReportRecord {
        private long accountId;
        private int clickUserCount;
        private int conversionsCost;
        private int conversionsCount;
        private BigDecimal conversionsRate;
        private BigDecimal cost;
        private BigDecimal cpc;
        private BigDecimal ctr;
        private String date;
        private int validClickCount;
        private int valuableClickCost;
        private int valuableClickCount;
        private BigDecimal valuableClickRate;
        private int viewCount;
        private int viewUserCount;
        private Integer retentionCount;
        private BigDecimal retentionCost;
        private BigDecimal retentionRate;
    }

    @Data
    public static class DailyPageInfo {
        private int page;
        private int pageSize;
        private int totalNumber;
        private int totalPage;
    }
}
