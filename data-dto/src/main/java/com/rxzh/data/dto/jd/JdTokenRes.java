package com.rxzh.data.dto.jd;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/5/28 11:09
 */
@Data
public class JdTokenRes implements Serializable {

    private String accessToken;

    private Integer expiresIn;

    private String refreshToken;

    private String scope;

    private String xid;

    private String tokenType;

    private String uid;
}
