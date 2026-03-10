package com.rxzh.data.persist.vo;

import lombok.Data;

@Data
public class LinkInfo {
    private String linkId;
    private Integer channelId;
    private Integer productId;
    private Integer taskId;
    private Integer advertiserId;
    private String advertiserSpaceId;
    private TrackResult trackResult;
    private Integer transformRate;
    private String advClickUrl;
    private Integer ruleId;
    private Integer ctid;

}
