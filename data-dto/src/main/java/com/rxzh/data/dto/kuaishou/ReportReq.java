package com.rxzh.data.dto.kuaishou;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/11 14:41
 */
@Data
public class ReportReq implements Serializable {

    private String startDate;
    private String endDate;
    private Long advertiserId;
    private String temporalGranularity;
    private Integer pageSize;
    private Integer page;

}
