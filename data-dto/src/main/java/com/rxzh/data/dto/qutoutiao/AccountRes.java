package com.rxzh.data.dto.qutoutiao;

import java.io.Serializable;

import lombok.Data;

/**
 * description: 广告账户信息<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/11 13:24
 */
@Data
public class AccountRes implements Serializable {

    private Integer code;

    private String message;

    private AccountData data;

    @Data
    public static class AccountData {

        private String username;

        private Long accountId;

        private Long balance;

        private Long compensation;

        private Long coupon;

        private String displayName;

    }

}
