package com.rxzh.data.dto.qutoutiao;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/6/4 16:29
 */
@Data
public class QttCosRes implements Serializable {
    private Integer code;
    private CosItem data;
    private String message;
    private String traceId;


    @Data
    public static class CosItem implements Serializable {
        private String accessKeyId;
        private String accessKeySecret;
        private Long appId;
        private String bucket;
        private String endPoint;
        private String expiresAt;
        private String securityToken;
    }
}
