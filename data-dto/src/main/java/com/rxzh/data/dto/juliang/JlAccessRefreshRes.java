package com.rxzh.data.dto.juliang;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/24 13:21
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class JlAccessRefreshRes implements Serializable {
    private int code;
    private String message;
    private JlAccessRefresh data;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class JlAccessRefresh implements Serializable {

        private String accessToken;
        private Integer expiresIn;
        private String refreshToken;
        private Integer refreshTokenExpiresIn;
    }
}
