package com.rxzh.data.dto.dmp;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/6/4 11:01
 */
public class CrowdBagDTO implements Serializable {

    private String crowdId;

    public String getCrowdId() {
        return crowdId;
    }

    public void setCrowdId(String crowdId) {
        this.crowdId = crowdId;
    }
}
