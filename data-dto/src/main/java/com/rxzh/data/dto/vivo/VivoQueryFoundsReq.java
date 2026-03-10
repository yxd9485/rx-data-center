package com.rxzh.data.dto.vivo;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/19 12:01
 */
@Data
public class VivoQueryFoundsReq implements Serializable {

    private String type;

    private String startDate;

    private String endDate;

    private Integer pageIndex =1;

    private Integer pageSize =100;
}
