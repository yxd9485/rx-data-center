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
public class QttTokenRes implements Serializable {

    private String accessToken;

    private Integer expiresIn;

    private String tokenType;

    private String refreshToken;


}
