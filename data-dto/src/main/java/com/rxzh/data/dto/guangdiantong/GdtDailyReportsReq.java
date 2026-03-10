package com.rxzh.data.dto.guangdiantong;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/5 11:00
 */
@Data
public class GdtDailyReportsReq implements Serializable {

    private String accessToken;
    private long timestamp;
    private String nonce;
    private long accountId;
    private String level;
    private String dateRange;
    private String groupBy;
    private String orderBy;
    private int page;
    private int pageSize;

    @Data
    public static class DateRangeItem {
        private String startDate;
        private String endDate;
    }

    @Data
    public static class OrderByItem {
        private String sortField;
        private String sortType;
    }

}
