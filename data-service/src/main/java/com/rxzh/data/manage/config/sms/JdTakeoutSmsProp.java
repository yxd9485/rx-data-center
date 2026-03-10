package com.rxzh.data.manage.config.sms;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 京东外卖短信相关配置
 *
 * 配置属性包括：
 * - signName: 短信签名名称。
 * - templateCode: 短信模板代码。
 */
@Data
@Component
@ConfigurationProperties(prefix = "jdtu.sms")
public class JdTakeoutSmsProp {
    private String signName;
    private String templateCode;
    //发送验证码间隔
    private Integer sendInterval;
    //验证码过期时间
    private Integer codeExpire;
}