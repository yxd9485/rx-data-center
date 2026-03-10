package com.rxzh.data.dto.baidu;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/10 10:59
 */
@Data
public class AuthTokenReq implements Serializable {
    private static final long serialVersionUID = 1L;

    // 应用 appid
    private String appId;
    // 临时授权码（数据来源：通过回调接口获取）
    private String authCode;
    // 应用持有的 secretKey
    private String secretKey;
    // 授权令牌获取模式，仅限：auth_code（授权码模式）
    private String grantType;
    // 同意授权的推广账户ID（数据来源：通过回调接口获取）
    private Long userId;
}
