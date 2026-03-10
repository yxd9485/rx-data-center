package com.rxzh.data.dto.dmp;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/6/4 15:31
 */
public class CrowdBagQueryRequest implements Serializable {
    private Long crowdId;

    public Long getCrowdId() {
        return crowdId;
    }

    public void setCrowdId(Long crowdId) {
        this.crowdId = crowdId;
    }
}
