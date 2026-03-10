package com.rxzh.data.dto.kuaishou;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/10 18:25
 */
@Data
public class ApprovalRes implements Serializable {
    private int code;
    private String message;
    private Approval data;

    @Data
    public static class Approval {
        private List<Long> details;
        private boolean isEnd;

    }
}
