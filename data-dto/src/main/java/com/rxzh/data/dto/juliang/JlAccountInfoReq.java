package com.rxzh.data.dto.juliang;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/24 17:54
 */
@Data
public class JlAccountInfoReq implements Serializable {

    private Long ccAccountId;

    private Integer page;

    private Integer pageSize;

    
}
