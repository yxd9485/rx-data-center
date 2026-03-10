package com.rxzh.data.dto.kuaishou;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/10 18:21
 */
@Data
public class ApprovalReq implements Serializable {
    /**
     * 申请应用后快手返回的 app_id
     */
    private Long appId;
    /**
     * 申请应用后快手返回的 secret
     */
    private String secret;
    /**
     * 查询的 access_token
     */
    private String accessToken;
    /**
     * 分页页码，必填
     */
    private Integer pageNo;
    /**
     * 分页每页展示条数，必填，最大值为 200
     */
    private Integer pageSize;

}
