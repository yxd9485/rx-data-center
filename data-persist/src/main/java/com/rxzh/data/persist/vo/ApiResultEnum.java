package com.rxzh.data.persist.vo;

import lombok.AllArgsConstructor;
import lombok.Getter;


@Getter
@AllArgsConstructor
public enum ApiResultEnum {
    /**
     * 200 成功
     * 9XX过滤
     * 5XX回调失败
     */
    SUCCESS(200, "success"),
    REPEAT(301, "repeat"),
    FILTER_RATE(901, "rate filter"),
    FILTER_COMPENSATION(902, "compensation filter"),
    PRODUCT_MULTI_TRANSFORM(903, "condition filter"),
    NET_ERROR(501, "unknown error"),
    FILTER_BLACK_PLAN(904, "black filter"),
    NO_CALLBACK(502, "param not exist"),
    SIGN_FAILED(503, "http sign failed"),
    MEDIA_CALLBACK_FAILED(504, "media callback failed"),
    PRODUCT_REPORT_FAILED(505, "product report failed");
    private Integer code;
    private String msg;
}
