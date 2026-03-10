package com.rxzh.data.dto.kuaishou;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/10 15:17
 */
@Data
public class AuthorizeTokenRes implements Serializable {
    private int code;
    private String message;
    private AuthorizeToken data;

    @Data
    public static class AuthorizeToken {
        private String accessToken;
        private Long refreshTokenExpiresIn;
        private String refreshToken;
        private Long accessTokenExpiresIn;
        private Long userId;
        private Long approvalType;
        private Long advertiserId;


    }

}
