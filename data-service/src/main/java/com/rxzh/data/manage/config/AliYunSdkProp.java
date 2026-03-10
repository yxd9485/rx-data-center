package com.rxzh.data.manage.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "sms.aliyun")
public class AliYunSdkProp {
    private String region;
    private String endpoint;
    private String accessKeyId;
    private String accessKeySecret;
}