package com.rxzh.data.persist.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/5/12 16:13
 */
@Data
public class WphExcelDataVo implements Serializable {
    private String createDate;
    private Integer customerCount =0;
}
