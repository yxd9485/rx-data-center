package com.rxzh.data.dto.juliang;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/24 11:53
 */
@Data
public class JlAccessTokenRes implements Serializable {

    private int code;
    private String message;
    private JlAccessToken data;

    @Data
    public static class JlAccessToken implements Serializable {

        private String accessToken;
        private Integer expiresIn;
        private String refreshToken;
        private Integer refreshTokenExpiresIn;
    }
}
