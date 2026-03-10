package com.rxzh.data.dto.baidu;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/19 11:09
 */
@Data
public class OauthUserInfoRes implements Serializable {

    private int code;

    private OauthUserInfo data;

    private String message;


    @Data
    public static class OauthUserInfo {

        private Long masterUid;

        private String masterName;

        private Long userAcctType;

        private List<Object> subUserList;

        private boolean hasNext;
    }

}
