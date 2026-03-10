package com.rxzh.data.dto.oppo.resp;

import lombok.Data;

import java.util.List;

/**
 * Oppo广告分页响应父类，包含分页公共字段
 */
@Data
public class OppoReportPageResp<T> {
    /**
     * 符合查询总数
     */
    private Integer totalCount;
    /**
     * 分页查询数量
     */
    private Integer itemCount;
    /**
     * 结果列表
     */
    private List<T> items;
}

