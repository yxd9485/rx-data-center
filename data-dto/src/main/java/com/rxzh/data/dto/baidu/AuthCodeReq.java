package com.rxzh.data.dto.baidu;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/10 10:34
 */
@Data
public class AuthCodeReq implements Serializable {

    private static final long serialVersionUID = 1L;
    private String appId;
    private String authCode;
    private String signature;
    private String state;
    private String timestamp;
    private Long userId;
}
