package com.rxzh.data.dto.dmp;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/6/4 14:45
 */
@Data
public class CrowdBagCreateRequest implements Serializable {

    private String matchType;

    private String crowdName;

    private String description;

    private String fileIds;

    private Integer expireDay;

    private Integer dataSource;
}
