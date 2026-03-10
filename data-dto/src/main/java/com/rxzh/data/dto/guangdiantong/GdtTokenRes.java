package com.rxzh.data.dto.guangdiantong;

import java.io.Serializable;

import lombok.Data;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/14 14:01
 */
@Data
public class GdtTokenRes implements Serializable {
    private int code;
    private String message;
    private OAuthTokenData data;

    @Data
    public static class OAuthTokenData {
        private String accessToken;
        private String refreshToken;
        private Integer accessTokenExpiresIn;
    }

}
