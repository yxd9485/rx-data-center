package com.rxzh.data.dto.base;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/14 18:26
 */
@Data
public class BusinessDTO implements Serializable {

    /**
     * 激活数
     */
    private Integer activation =0;

    /**
     * 次留数
     */
    private Integer numberLeft =0;

    /**
     * 次留率
     */
    private BigDecimal numberLeftRate;


}
