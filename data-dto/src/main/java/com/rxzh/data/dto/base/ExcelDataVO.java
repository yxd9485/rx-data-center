package com.rxzh.data.dto.base;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/28 19:52
 */
@Data
public class ExcelDataVO implements Serializable {

    private String startTime;

    private String agentName;

    private String canlPip;

    private String project;

    private String projectName;

    private String accountName;

    private String accountId;

    private String strategyType;

    private String sourceId;

    private String adid;

    private String channelId;


}
