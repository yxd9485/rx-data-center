package com.rxzh.data.dto.guangdiantong;

import java.io.Serializable;
import java.util.List;

import lombok.Data;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/26 16:27
 */
@Data
public class GdtAuthorizationRes implements Serializable {
    private int code;
    private String message;
    private GdtAuthorization data;

    @Data
    public static class GdtAuthorization {
        private String accessToken;
        private String refreshToken;
        private Long accessTokenExpiresIn;
        private Long refreshTokenExpiresIn;
        private AuthorizerInfoItem authorizerInfo;
    }

    @Data
    public static class AuthorizerInfoItem {
        private Long accountId;
        private List<String> scopeList;
        private String accountRoleType;
        private String wechatAccountId;
        private String accountType;
        private String roleType;
        private String accountName;
        private String loginName;
    }


}
