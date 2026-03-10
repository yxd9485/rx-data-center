package com.rxzh.data.dto.dmp;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/6/4 15:33
 */
public class CrowdBagQueryDTO implements Serializable {

    private Long crowdId;

    private Integer crowdStatus;

    private Integer pushStatus;

    private String msg;

    private Integer isAllowUpdate;

    private String matchType;

    public Long getCrowdId() {
        return crowdId;
    }

    public void setCrowdId(Long crowdId) {
        this.crowdId = crowdId;
    }

    public Integer getCrowdStatus() {
        return crowdStatus;
    }

    public void setCrowdStatus(Integer crowdStatus) {
        this.crowdStatus = crowdStatus;
    }

    public Integer getPushStatus() {
        return pushStatus;
    }

    public void setPushStatus(Integer pushStatus) {
        this.pushStatus = pushStatus;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public Integer getIsAllowUpdate() {
        return isAllowUpdate;
    }

    public void setIsAllowUpdate(Integer isAllowUpdate) {
        this.isAllowUpdate = isAllowUpdate;
    }

    public String getMatchType() {
        return matchType;
    }

    public void setMatchType(String matchType) {
        this.matchType = matchType;
    }
}
