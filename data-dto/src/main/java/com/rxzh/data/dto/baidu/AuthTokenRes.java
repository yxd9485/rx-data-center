package com.rxzh.data.dto.baidu;

import lombok.Data;

import java.io.Serializable;
import java.util.Map;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/10 10:59
 */
@Data
public class AuthTokenRes implements Serializable {

    private int code;
    private String message;
    private AuthToken data;

    @Data
    public static class AuthToken {
        private String accessToken;
        private String refreshToken;
        private String expiresTime;
        private String refreshExpiresTime;
        private Integer expiresIn;
        private Integer refreshExpiresIn;
        private Map<String, String> scope;
        private long userId;
        private String openId;
    }
}
