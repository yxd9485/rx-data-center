package com.rxzh.data.dto.guangdiantong;

import java.io.Serializable;
import java.util.List;

import lombok.Data;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/27 18:38
 */
@Data
public class GdtOrganizationAccountRelationRes implements Serializable {
    private int code;
    private String message;
    private String messageCn;
    private OrganizationAccountRelation data;
    private String traceId;

    @Data
    public static class OrganizationAccountRelation implements Serializable {
        private List<OrganizationAccountItem> list;
        private RelationPageInfo pageInfo;
    }


    @Data
    public static class OrganizationAccountItem implements Serializable {
        private Long accountId;
        private String corporationName;
        private boolean isAdx;
        private boolean isMp;
    }

    @Data
    public static class RelationPageInfo implements Serializable {
        private int page;
        private int pageSize;
        private int totalNumber;
        private int totalPage;
    }


}
