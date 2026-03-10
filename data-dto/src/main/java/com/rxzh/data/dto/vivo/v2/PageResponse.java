package com.rxzh.data.dto.vivo.v2;

import com.rxzh.data.dto.vivo.v2.resp.PageInfo;
import lombok.Data;

import java.util.List;

@Data
public class PageResponse<T> {

    private PageInfo pageInfo;

    private List<T> list;

}
