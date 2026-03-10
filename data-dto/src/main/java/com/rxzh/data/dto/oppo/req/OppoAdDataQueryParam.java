package com.rxzh.data.dto.oppo.req;

import lombok.Data;

import java.util.List;

/**
 * Oppo广告数据查询请求类
 */
@Data
public class OppoAdDataQueryParam extends OppoAdDataBaseReq {
    /**
     * 广告组ID集合
     */
    private List<String> adGroupIds;
    /**
     * 推广流量集合 1.全流量场景，2自由流量，3联盟流量
     */
    private List<String> extensionFlowList;
    /**
     * 推广目标集合 1:链接推广 2:应用推广 3:快应用推广 7:微信小程序推广 8:直播推广
     */
    private List<String> extensionTypeList;
    /**
     * 流量场景集合 0默认值无意义、1全流量推广、2精选推广、3安装有礼、4开机必备、5搜索、6信息流、7Banner、8开屏、9插屏、10原生、11激励视频、12联盟不限、13展示优选、14通知栏、15网络消息
     */
    private List<String> flowSceneList;
    /**
     * 计划id集合
     */
    private List<String> planIds;
    /**
     * 创意规格id集合
     */
    private List<Integer> globalSpecIdList;
    /**
     * 是否过滤真实消耗等于0的数据，1：过滤；其余不过滤
     */
    private Integer filter_zero;
    /**
     * 广告id集合
     */
    private List<String> adIds;
    /**
     * ocpc类型ID集合
     */
    private List<String> ocpcTypeList;
    /**
     * 深度ocpc类型ID集合
     */
    private List<String> deepOcpcTypeList;
    /**
     * 查询分组字段，支持分组的字段：ad_group_id、ad_id、app_id、owner_id、plan_id
     * 注意：设置了用该字段后，返回的数据时是已经经过聚合后的数据，所以只能关注该维度字段和指标字段的值，其他维度的值是随机的。
     */
    private String groupByColumn;
    /**
     * 消耗金额大于
     */
    private Integer costFloor;
    /**
     * 消耗金额小于
     */
    private Integer costCeiling;
    /**
     * 曝光量大于
     */
    private Integer exposeFloor;
    /**
     * 曝光量小于
     */
    private Integer exposeCeiling;
    /**
     * 点击量大于
     */
    private Integer clickFloor;
    /**
     * 点击量小于
     */
    private Integer clickCeiling;
    /**
     * 下载量大于
     */
    private Integer downloadFloor;
    /**
     * 下载量小于
     */
    private Integer downloadCeiling;
    /**
     * ecpm大于
     */
    private Integer ecpmFloor;
    /**
     * ecpm小于
     */
    private Integer ecpmCeiling;
    /**
     * 额外选项，可选：1. skip_total，传入该值时，返回的数据中不再包含totalCount数据，可以提高查询响应速度
     */
    private String extra;
}
