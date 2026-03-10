package com.rxzh.data.dto.kuaishou;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/10 16:06
 */
@Data
public class RefreshTokenReq implements Serializable {

    private Long appId;

    private String secret;

    private String refreshToken;
}
