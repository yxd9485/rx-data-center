package com.rxzh.data.dto.base;

import lombok.Data;

import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/5/23 18:50
 */
@Data
public class PageResult<T> {
    private List<T> data;
    private Integer totalCount;
    private Integer currentPage;
    private Integer pageSize;
}
