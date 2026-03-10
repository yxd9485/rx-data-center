package com.rxzh.data.dto.guangdiantong;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/27 19:06
 */
@Data
public class GdtBaseRequest implements Serializable {
    private String accessToken;
    private Long timestamp;
    private String nonce;
}
