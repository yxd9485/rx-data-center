package com.rxzh.data.dto.guangdiantong;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/4 18:36
 */
@Data
public class GdtDailyBalanceReportRes implements Serializable {

    private int code;
    private String message;
    private String messageCn;
    private DailyBalanceReport data;

    @Data
    public static class DailyBalanceReport implements Serializable {
        private DailyBalancePage pageInfo ;
        private List<DailyBalanceItem> list;
    }

    @Data
    public static class DailyBalancePage implements Serializable {
        private int page;
        private int pageSize;
        private int totalNumber;
        private int totalPage;
    }

    @Data
    public static class DailyBalanceItem implements Serializable {
        private long accountId;
        private String fundType;
        private long time;
        private long deposit;
        private long paid;
        private long transIn;
        private long transOut;
        private long creditModify;
        private long balance;
        private long preauthBalance;
        private long preauthOutPay;
        private long preauthInRefund;
        private long acctOutPayShare;
        private long acctOutPay;
        private long shareOutPay;
    }




}
