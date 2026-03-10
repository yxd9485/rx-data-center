package com.rxzh.data.dto.qutoutiao;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/8 14:34
 */
@Data
public class OcpxQttAdTrackReq implements Serializable {

    private String adid;
    private String cid;
    private String sid;
    private String sidmd5;
    private String os;
    private String imeimd5;
    private String idfamd5;
    private String ts;
    private String tsms;
    private String callback_url;
    private String unit;
    private String plan;
    private String uid;
    private String ua;
    private String androididmd5;
    private String ip;
    private String ipmd5;
    private String oaid;
    private String oaidmd5;
    // 即将废弃的字段
    private String caid;
    private String caid_version;
    private String last_caid;
    private String last_caid_version;
    private String caid_info;
    private String caid_md5_info;

    private String dp_link;

    private String screen_width;

    private String screen_height;

    private String product_name;
}
