package com.rxzh.data.manage.entity.vo.req;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.rxzh.data.utils.JsonUtils;
import lombok.Data;

import java.time.ZonedDateTime;

@Data
public class JdTakeoutReq {

    private ZonedDateTime clickTime;
    private String formVersion;
    private String adid;
    private String restaurantName;
    private String contactName;
    private String contactInfo;
    private String contactType;
    private String enterpriseWechat;
    private String captcha;
}