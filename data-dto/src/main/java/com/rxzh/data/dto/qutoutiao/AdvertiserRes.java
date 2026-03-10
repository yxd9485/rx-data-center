package com.rxzh.data.dto.qutoutiao;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/11 11:36
 */
@Data
public class AdvertiserRes implements Serializable {

    private List<AuthInfo> authInfo;

    private TokenInfo tokenInfo;


    @Data
    public static class AuthInfo implements Serializable {

        private Long accountId;

        private String name;

        private String role;


    }

    @Data
    public static class TokenInfo implements Serializable {

        private String token;
        private String createdAt;
        private String expiresAt;
        private Integer minuteLimit;
        private Integer dayLimit;
        private Integer dayRemain;
    }
}
