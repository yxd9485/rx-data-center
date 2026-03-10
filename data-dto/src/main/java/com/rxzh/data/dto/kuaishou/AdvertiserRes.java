package com.rxzh.data.dto.kuaishou;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/10 19:03
 */
@Data
public class AdvertiserRes implements Serializable {
    private int code;
    private Advertiser data;
    private String message;
    private String requestId;

    @Data
    public static class Advertiser implements Serializable {
        private static final long serialVersionUID = 1L;

        private Long userId;
        private String corporationName;
        private String userName;
        private String productName;
        private Long industryId;
        private String industryName;
        private Long primaryIndustryId;
        private String primaryIndustryName;
        private Integer deliveryType;
        private Integer effectFirst;
    }
}
