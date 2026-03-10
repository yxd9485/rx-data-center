package com.rxzh.data.persist.dao.rx.data.model;

import lombok.Data;

@Data
public class VivoConfigDto {

    private Integer id;
    private String accessToken;
    private String type;
    private String uuid;
    private String sourceId;
    private String appName;

}
