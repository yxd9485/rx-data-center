package com.rxzh.data.dto.juliang;

import java.io.Serializable;

import lombok.Data;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/25 17:44
 */
@Data
public class JlAdvertiserReportReq implements Serializable {

    private Long advertiserId;

    private String startDate;

    private String endDate;

    private Integer page;

    private Integer pageSize;




}
