package com.rxzh.data.dto.vivo;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/5/6 19:22
 */
@Data
public class OauthRes implements Serializable {

    private Integer code;
    private String message;
    private OauthToken data;

    @Data
    public static class OauthToken implements Serializable {
        private String accessToken;
        private String refreshToken;
        private String tokenDate;
        private String refreshTokenDate;
    }
}
