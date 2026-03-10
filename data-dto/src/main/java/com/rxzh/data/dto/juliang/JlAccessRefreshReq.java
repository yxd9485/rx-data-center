package com.rxzh.data.dto.juliang;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/24 13:21
 */
@Data
public class JlAccessRefreshReq implements Serializable {
    private static final long serialVersionUID = 1L;
    private Long appId;
    private String secret;
    private String grantType;
    private String refreshToken;

}
