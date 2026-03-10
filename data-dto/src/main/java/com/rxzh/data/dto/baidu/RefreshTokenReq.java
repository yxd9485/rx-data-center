package com.rxzh.data.dto.baidu;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/10 13:49
 */
@Data
public class RefreshTokenReq implements Serializable {

    private String appId;

    private String refreshToken;

    private String secretKey;

    private Long userId;
}
