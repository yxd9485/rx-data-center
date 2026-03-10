package com.rxzh.data.dto.honor;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/5/23 18:45
 */
@Data
public class HonorCustomerReq implements Serializable {

    private Integer pageIndex;

    private Integer pageSize;

}
