package com.rxzh.data.persist.vo;

import lombok.Data;

import java.io.Serializable;

@Data
public class AccountProductConversionDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String linkId;
    private String productTransformName;
    private String productTransformValue;
    private Integer conversion = 0;

}
