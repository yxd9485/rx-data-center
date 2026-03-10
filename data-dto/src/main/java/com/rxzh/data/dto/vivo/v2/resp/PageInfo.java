package com.rxzh.data.dto.vivo.v2.resp;

import lombok.Data;

@Data
public class PageInfo {
    private int pageCount;
    private int pageIndex;
    private int pageSize;
    private int rowCount;

}