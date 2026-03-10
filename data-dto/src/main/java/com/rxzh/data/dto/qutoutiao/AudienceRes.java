package com.rxzh.data.dto.qutoutiao;

import lombok.Data;

import java.io.Serializable;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/6/4 17:06
 */
@Data
public class AudienceRes implements Serializable {

    private Integer code;
    private AudienceItem data;
    private String message;

    @Data
    public static class AudienceItem {
        private Long audienceId;
    }
}
