package com.rxzh.data.dto.vivo;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/18 15:09
 */
@Data
public class OneAccountRes implements Serializable {
    private Integer code;
    private String message;
    private OneAccount data;

    @Data
    public static class OneAccount {
        private static final long serialVersionUID = 1L;

        private Integer balance1State;
        private Integer balance4State;
        private boolean isLastProtocol;
        private String idCardNo;
        private String companyName;
        private Integer type;
        private Integer dailyBudgetState;
        private String uuid;
        private Integer platform;
        private Integer adIndustry1;
        private Integer auditState;
        private Integer adIndustry2;
        private Integer registerSource;
        private Integer adAuditReviewResult;
        private String businessLicenseScan;
        private long balance;
        private long disFeedBalance;
        private long disLeagueBalance;
        private String protocolVersion;
        private Integer balance3State;
        private String email;
        private String showName;
        private Integer level;
        private long minDailyBudgetThreshold;
        private Integer dataVersion;
        private long disGeneralBalance;
        private Integer balance2State;
        private String businessLicenseNo;
        private String idCardFront;
        private Long createTime;
        private Integer firstUpdateState;
        private long maxDailyBudget;
        private long dailyBudget;
        private String name;
        private long disAppstoreBalance;
        private long minDailyBudget;
        private String category;
        private Integer hasParent;
        private Integer status;
    }
}
