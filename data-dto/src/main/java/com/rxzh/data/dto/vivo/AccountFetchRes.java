package com.rxzh.data.dto.vivo;

import java.io.Serializable;

import lombok.Data;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/18 17:44
 */
@Data
public class AccountFetchRes implements Serializable {
    private int code;
    private String message;
    private AccountFetch data;

    @Data
    public static class AccountFetch {
        private static final long serialVersionUID = 1L;

        private int balance1State;
        private long minDailyBudgetThreshold;
        private int balance4State;
        private long disGeneralBalance;
        private int balance2State;
        private long dailyExpend;
        private int dailyBudgetState;
        private String uuid;
        private long balance;
        private long maxDailyBudget;
        private long dailyBudget;
        private int dailyBudgetChangeLimit;
        private long disFeedBalance;
        private long disLeagueBalance;
        private String name;
        private long disAppstoreBalance;
        private long minDailyBudget;
        private int balance3State;


    }
}
