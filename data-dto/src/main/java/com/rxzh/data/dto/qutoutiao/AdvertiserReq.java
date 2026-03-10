package com.rxzh.data.dto.qutoutiao;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/11 11:52
 */
@Data
public class AdvertiserReq implements Serializable {

    private String clientId;

    private String tokenType;

    private String token;
}
