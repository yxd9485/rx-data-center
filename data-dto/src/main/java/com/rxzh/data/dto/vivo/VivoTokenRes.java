package com.rxzh.data.dto.vivo;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/17 17:53
 */
@Data
public class VivoTokenRes implements Serializable {

    private String accessToken;

    private String refreshToken;

    private String tokenDate;

    private String refreshTokenDate;
}
