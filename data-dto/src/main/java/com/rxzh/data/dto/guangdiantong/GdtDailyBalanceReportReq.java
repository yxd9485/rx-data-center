package com.rxzh.data.dto.guangdiantong;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/4 18:45
 */
@Data
public class GdtDailyBalanceReportReq implements Serializable {

    private String accessToken;

    private Long timestamp;

    private String nonce;

    private Long accountId;

    private DateRangeTime dateRange;

    private Integer page;

    private Integer pageSize;

    @Data
    public static class DateRangeTime implements Serializable {

        private String startDate;

        private String endDate;
    }

}
