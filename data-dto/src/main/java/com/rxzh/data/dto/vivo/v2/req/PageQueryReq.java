package com.rxzh.data.dto.vivo.v2.req;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageQueryReq {

    private Integer pageIndex;

    private Integer pageSize;
}