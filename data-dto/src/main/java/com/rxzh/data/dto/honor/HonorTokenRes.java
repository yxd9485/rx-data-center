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
public class HonorTokenRes implements Serializable {

    private String accessToken;

    private Integer expiresIn;

    private Integer refreshExpiresIn;

    private String tokenType;
}
