package com.rxzh.data.dto.vivo;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/21 23:33
 */
@Data
public class CallBackReport implements Serializable {

    private Integer type;

    private String fromDate;

    private String toDate;
}
