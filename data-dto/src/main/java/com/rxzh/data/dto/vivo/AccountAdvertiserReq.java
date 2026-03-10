package com.rxzh.data.dto.vivo;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/18 11:11
 */
@Data
public class AccountAdvertiserReq implements Serializable {

    private Integer pageIndex;

    private Integer pageSize;
}
