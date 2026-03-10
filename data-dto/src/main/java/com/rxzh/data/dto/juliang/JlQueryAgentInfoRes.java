package com.rxzh.data.dto.juliang;

import java.io.Serializable;
import java.util.List;

import lombok.Data;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/25 11:42
 */
@Data
public class JlQueryAgentInfoRes implements Serializable {
    // 响应状态码，0 通常表示成功
    private Integer code;
    // 响应消息，通常用于描述响应状态
    private String message;
    // 请求的唯一标识，用于跟踪请求
    private String requestId;
    // 响应的数据部分
    private JlQueryAgentInfo data;


    @Data
    public static class JlQueryAgentInfo {
        private List<JlQueryAgentItem> accountDetailList;
    }

    @Data
    public static class JlQueryAgentItem {
        private static final long serialVersionUID = 1L;

        // 广告公司 ID
        private Integer advCompanyId;
        // 广告公司名称
        private String advCompanyName;
        // 广告商 ID
        private Long advertiserId;
        // 广告商名称
        private String advertiserName;
        // 广告商状态
        private String advertiserStatus;
        // 授权过期日期
        private String authExpireDate;
        // 绑定时间
        private String bindTime;
        // 品牌合作伙伴列表
        private List<Object> brandCollaborators;
        // 品牌优化器 ID
        private Integer brandOptimizerId;
        // 品牌优化器名称
        private String brandOptimizerName;
        // 合作伙伴列表
        private List<Object> collaborators;
        // 联系人姓名
        private String contactName;
        // 创建时间
        private String createTime;
        // 客户销售名称
        private String customerSaleName;
        // 一级代理公司 ID
        private Long firstAgentCompanyId;
        // 一级代理公司名称
        private String firstAgentCompanyName;
        // 一级代理 ID
        private Long firstAgentId;
        // 一级代理名称
        private String firstAgentName;
        // 一级行业名称
        private String firstIndustryName;
        // 优化器 ID
        private Integer optimizerId;
        // 优化器名称
        private String optimizerName;
        // 二级行业名称
        private String secondIndustryName;
        // 自主运营标签
        private String selfOperationTag;
    }

}
