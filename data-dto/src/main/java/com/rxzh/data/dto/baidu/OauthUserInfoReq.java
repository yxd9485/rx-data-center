package com.rxzh.data.dto.baidu;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/19 11:04
 */
@Data
public class OauthUserInfoReq implements Serializable {

    private String openId;

    private String accessToken;

    private String userId;
}
