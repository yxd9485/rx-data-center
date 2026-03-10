package com.rxzh.data.dto.qutoutiao;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/6 19:57
 */
@Data
public class QttReportReq implements Serializable {

    private String startDate;
    private String endDate;
    private String level;
    private List<String> groupBy;
    private int page;
    private int pageSize;
    private String timeGranularity;
    private List<String> fields;
    private String orderField;
    private String orderType;
}
