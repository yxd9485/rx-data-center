package com.rxzh.data.dto.base;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/6/10 14:53
 */
@Data
public class CrowdPackRequest implements Serializable {

    /**
     * 推送任务名称
     */
    private String jobName;
    /**
     * 人群包名
     */
    private String crowdPackName;

    /**
     * 渠道id
     */
    private Integer channelId;
    /**
     * 推送账户id
     */
    private List<String> accountIds;

    /**
     * 设备类型
     */
    private String deviceType;
    /**
     * 	有效期（天）
     */
    private Integer expireDay;

    /**
     * 文件类型  0-单列文件（默认）  2-多列文件
     */
    private Integer dataSource;




}
