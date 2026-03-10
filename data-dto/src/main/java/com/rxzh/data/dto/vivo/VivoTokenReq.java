package com.rxzh.data.dto.vivo;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/17 17:40
 */
@Data
public class VivoTokenReq implements Serializable {

    private String clientId;

    private String clientSecret;

    private String refreshToken;

}
