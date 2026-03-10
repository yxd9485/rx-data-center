package com.rxzh.data.dto.vivo.v2.resp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;


@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class AccountAgentFetchResp {
    @JsonProperty("registerSource")
    private Integer registerSource;
    
    @JsonProperty("level")
    private Integer level;
    
    @JsonProperty("companyName")
    private String companyName;
    
    @JsonProperty("name")
    private String name;
    
    @JsonProperty("uuid")
    private String uuid;
    
    @JsonProperty("status")
    private Integer status;
    
}