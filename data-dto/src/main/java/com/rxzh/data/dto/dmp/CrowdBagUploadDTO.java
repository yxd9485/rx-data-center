package com.rxzh.data.dto.dmp;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/6/4 11:05
 */

public class CrowdBagUploadDTO implements Serializable {

    /**
     * 人群标识
     */
    private String bagTag;


    public String getBagTag() {
        return bagTag;
    }

    public void setBagTag(String bagTag) {
        this.bagTag = bagTag;
    }
}
