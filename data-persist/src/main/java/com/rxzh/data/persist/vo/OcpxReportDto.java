package com.rxzh.data.persist.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/4/3 21:10
 */
@Data
public class OcpxReportDto implements Serializable {
    private String date;
    private String channelName;
    private String productName;
    private String transformName;
    private String accountId;
    private Integer conversion = 0;
    private Integer conversionMedia = 0;
}
