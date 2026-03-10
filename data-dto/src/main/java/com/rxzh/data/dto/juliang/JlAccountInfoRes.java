package com.rxzh.data.dto.juliang;

import java.io.Serializable;
import java.util.List;

import lombok.Data;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/24 17:43
 */
@Data
public class JlAccountInfoRes implements Serializable {

    private int code;
    private String message;
    private String requestId;
    private JlAccountInfo data;


    @Data
    public static class JlAccountInfo {
        private PageInfo pageInfo;
        private List<Advertiser> list;
    }

    @Data
    public static class PageInfo {
        private int totalNumber;
        private int totalPage;
        private int pageSize;
        private int page;
    }

    @Data
    public static class Advertiser {
        private static final long serialVersionUID = 1L;

        private String advertiserName;
        private long advertiserId;
        private String advertiserType;

    }

}
