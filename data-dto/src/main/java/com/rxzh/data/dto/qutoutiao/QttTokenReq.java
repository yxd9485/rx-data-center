package com.rxzh.data.dto.qutoutiao;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/10 18:55
 */
@Data
public class QttTokenReq implements Serializable {

    private String clientId;

    private String refreshToken;
}
