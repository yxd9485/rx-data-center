package com.rxzh.data.dto.honor;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/5/24 00:10
 */
@Data
public class HonorCustomerReportReq implements Serializable {

    private String startTime;

    private String endTime;

    private String accountIdOrName;

    private Integer pageIndex;

    private Integer pageSize;

}
