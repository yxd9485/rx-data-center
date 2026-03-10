package com.rxzh.data.dto.honor;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/5/13 17:56
 */
@Data
public class HonorTokenReq implements Serializable {

    private String grantType;

    private String clientId;

    private String clientSecret;
}
