package com.rxzh.data.dto.dmp;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/6/4 11:10
 */
public class CrowdBagUploadRequest implements Serializable {

    /**
     * 媒体标识
     */
    private String advertiserId;
    /**
     * 文件MD5值
     */
    private String md5;
    /**
     * oss路径
     */
    private String ossPath;


    public String getOssPath() {
        return ossPath;
    }

    public void setOssPath(String ossPath) {
        this.ossPath = ossPath;
    }


    public String getMd5() {
        return md5;
    }

    public void setMd5(String md5) {
        this.md5 = md5;
    }

    public String getAdvertiserId() {
        return advertiserId;
    }

    public void setAdvertiserId(String advertiserId) {
        this.advertiserId = advertiserId;
    }
}
