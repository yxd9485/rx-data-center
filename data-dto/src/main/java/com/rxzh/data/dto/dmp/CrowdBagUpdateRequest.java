package com.rxzh.data.dto.dmp;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/6/4 15:54
 */
public class CrowdBagUpdateRequest implements Serializable {

    private Long crowdId;

    private String matchType;

    private String fileIds;

    private Integer updateMode;

    private Integer dataSource;

    public Long getCrowdId() {
        return crowdId;
    }

    public void setCrowdId(Long crowdId) {
        this.crowdId = crowdId;
    }

    public String getMatchType() {
        return matchType;
    }

    public void setMatchType(String matchType) {
        this.matchType = matchType;
    }

    public String getFileIds() {
        return fileIds;
    }

    public void setFileIds(String fileIds) {
        this.fileIds = fileIds;
    }

    public Integer getUpdateMode() {
        return updateMode;
    }

    public void setUpdateMode(Integer updateMode) {
        this.updateMode = updateMode;
    }

    public Integer getDataSource() {
        return dataSource;
    }

    public void setDataSource(Integer dataSource) {
        this.dataSource = dataSource;
    }
}
