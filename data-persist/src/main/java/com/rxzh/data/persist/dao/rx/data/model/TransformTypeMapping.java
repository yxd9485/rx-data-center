package com.rxzh.data.persist.dao.rx.data.model;

import lombok.Data;

@Data
public class TransformTypeMapping {

    private Integer ruleId;
    private Integer productTransformId;
    private String productTransformValue;
    private Integer channelTransformId;
    private String channelTransformValue;

}
