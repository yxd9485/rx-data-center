package com.rxzh.data.dto.oppo.resp;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.Data;

@Data
@JsonNaming(PropertyNamingStrategy.SnakeCaseStrategy.class)
public class OppoAdDataQueryItem {
    /** 广告组id */
    @JsonProperty("ad_group_id")
    private String adGroupId;
    /** 数据日期 yyyyMMdd 或 yyyyMMddHH */
    @JsonProperty("ftime")
    private Long ftime;
    /** 广告组名称 */
    @JsonProperty("ad_group_name")
    private String adGroupName;
    /** 广告id */
    @JsonProperty("ad_id")
    private String adId;
    /** 广告名称 */
    @JsonProperty("ad_name")
    private String adName;
    /** 应用id */
    @JsonProperty("app_id")
    private String appId;
    /** 应用名称 */
    @JsonProperty("app_name")
    private String appName;
    /** 点击量 */
    @JsonProperty("click")
    private String click;
    /** 点击均价（单位：分） */
    @JsonProperty("click_price")
    private String clickPrice;
    /** 点击率 */
    @JsonProperty("click_rate")
    private String clickRate;
    /** 激活数 */
    @JsonProperty("convert_active")
    private String convertActive;
    /** 激活成本 */
    @JsonProperty("convert_active_price")
    private String convertActivePrice;
    /** 应用内信贷激活数 */
    @JsonProperty("convert_app_credit")
    private String convertAppCredit;
    /** 应用内信贷激活成本 */
    @JsonProperty("convert_app_credit_price")
    private String convertAppCreditPrice;
    /** 应用内自定义激活数 */
    @JsonProperty("convert_app_custom")
    private String convertAppCustom;
    /** 应用内自定义激活成本 */
    @JsonProperty("convert_app_custom_price")
    private String convertAppCustomPrice;
    /** 应用内订单激活数 */
    @JsonProperty("convert_app_order")
    private String convertAppOrder;
    /** 应用内订单激活成本 */
    @JsonProperty("convert_app_order_price")
    private String convertAppOrderPrice;
    /** 应用内支付激活数 */
    @JsonProperty("convert_app_pay")
    private String convertAppPay;
    /** 应用内支付激活成本 */
    @JsonProperty("convert_app_pay_price")
    private String convertAppPayPrice;
    /** 深度转化数 */
    @JsonProperty("convert_dp")
    private String convertDp;
    /** 深度转化成本 */
    @JsonProperty("convert_dp_price")
    private String convertDpPrice;
    /** 注册激活数 */
    @JsonProperty("convert_register")
    private String convertRegister;
    /** 注册激活成本 */
    @JsonProperty("convert_register_price")
    private String convertRegisterPrice;
    /** 留存激活数 */
    @JsonProperty("convert_retention")
    private String convertRetention;
    /** 留存激活成本 */
    @JsonProperty("convert_retention_price")
    private String convertRetentionPrice;
    /** 消耗金额（单位：分） */
    @JsonProperty("cost")
    private String cost;
    /** 下载量 */
    @JsonProperty("download")
    private String download;
    /** 下载均价（单位：分） */
    @JsonProperty("download_price")
    private String downloadPrice;
    /** 下载转化率 */
    @JsonProperty("download_rate")
    private String downloadRate;
    /** 深度转化-应用内订单数 */
    @JsonProperty("dp_app_order_nums")
    private String dpAppOrderNums;
    /** 深度转化-应用内订单成本 */
    @JsonProperty("dp_app_order_price")
    private String dpAppOrderPrice;
    /** 深度转化-激活数 */
    @JsonProperty("dp_convert_activation_nums")
    private String dpConvertActivationNums;
    /** 深度转化-激活成本 */
    @JsonProperty("dp_convert_activation_price")
    private String dpConvertActivationPrice;
    /** 深度转化-注册数 */
    @JsonProperty("dp_convert_register_nums")
    private String dpConvertRegisterNums;
    /** 深度转化-注册成本 */
    @JsonProperty("dp_convert_register_price")
    private String dpConvertRegisterPrice;
    /** 深度转化-用户转化数 */
    @JsonProperty("dp_ud_convert_nums")
    private String dpUdConvertNums;
    /** 深度转化-用户转化成本 */
    @JsonProperty("dp_ud_convert_price")
    private String dpUdConvertPrice;
    /** 千次展示成本 */
    @JsonProperty("ecpm")
    private String ecpm;
    /** 曝光量 */
    @JsonProperty("expose")
    private String expose;
    /** 扩展流量 */
    @JsonProperty("extension_flow")
    private String extensionFlow;
    /** 扩展类型 */
    @JsonProperty("extension_type")
    private String extensionType;
    /** 流量场景 */
    @JsonProperty("flow_scene")
    private String flowScene;
    /** 表单提交数 */
    @JsonProperty("form_cnt")
    private String formCnt;
    /** 表单价格 */
    @JsonProperty("form_price")
    private String formPrice;
    /** 全局规格id */
    @JsonProperty("global_spec_id")
    private String globalSpecId;
    /** 负责人id */
    @JsonProperty("owner_id")
    private String ownerId;
    /** 负责人名称 */
    @JsonProperty("owner_name")
    private String ownerName;
    /** 计划id */
    @JsonProperty("plan_id")
    private String planId;
    /** 计划名称 */
    @JsonProperty("plan_name")
    private String planName;
    /** 快应用支付激活数 */
    @JsonProperty("quick_app_pay")
    private String quickAppPay;
    /** 快应用支付激活成本 */
    @JsonProperty("quick_app_pay_price")
    private String quickAppPayPrice;
    /** 留存激活率 */
    @JsonProperty("convert_retention_rate")
    private String convertRetentionRate;
    /** 快应用关键行为数 */
    @JsonProperty("quick_app_act_num")
    private String quickAppActNum;
    /** 快应用关键行为成本 */
    @JsonProperty("quick_app_act_cost")
    private String quickAppActCost;
    /** 表单价格率 */
    @JsonProperty("form_price_rate")
    private String formPriceRate;
    /** 表单关键行为数 */
    @JsonProperty("form_key_act_nums")
    private String formKeyActNums;
    /** 表单关键行为价格 */
    @JsonProperty("form_key_act_price")
    private String formKeyActPrice;
    /** 效果咨询数 */
    @JsonProperty("effect_consult_nums")
    private String effectConsultNums;
    /** 效果咨询价格 */
    @JsonProperty("effect_consult_price")
    private String effectConsultPrice;
    /** 微信关注数 */
    @JsonProperty("wechat_focus_nums")
    private String wechatFocusNums;
    /** 微信关注价格 */
    @JsonProperty("wechat_focus_price")
    private String wechatFocusPrice;
    /** 网页购买数 */
    @JsonProperty("web_page_buy_nums")
    private String webPageBuyNums;
    /** 网页购买价格 */
    @JsonProperty("web_page_buy_price")
    private String webPageBuyPrice;
    /** 电话拨打数 */
    @JsonProperty("call_up_nums")
    private String callUpNums;
    /** 电话拨打价格 */
    @JsonProperty("call_up_price")
    private String callUpPrice;
    /** 快应用快速链接数 */
    @JsonProperty("qapp_quick_lnk_nums")
    private String qappQuickLnkNums;
    /** 快应用快速链接价格 */
    @JsonProperty("qapp_quick_lnk_price")
    private String qappQuickLnkPrice;
    /** 深度转化-留存数 */
    @JsonProperty("dp_convert_retention_nums")
    private String dpConvertRetentionNums;
    /** 深度转化-留存成本 */
    @JsonProperty("dp_convert_retention_price")
    private String dpConvertRetentionPrice;
    /** 微信小游戏注册数 */
    @JsonProperty("wechat_game_register")
    private String wechatGameRegister;
    /** 微信小游戏注册价格 */
    @JsonProperty("wechat_game_register_price")
    private String wechatGameRegisterPrice;
    /** 微信小游戏支付数 */
    @JsonProperty("wechat_game_pay")
    private String wechatGamePay;
    /** 微信小游戏支付价格 */
    @JsonProperty("wechat_game_pay_price")
    private String wechatGamePayPrice;
    /** 支付次数 */
    @JsonProperty("pay_nums")
    private String payNums;
    /** 每次支付价格 */
    @JsonProperty("pay_per_price")
    private String payPerPrice;
    /** 微信小游戏支付成本 */
    @JsonProperty("wechat_game_pay_cost")
    private String wechatGamePayCost;
    /** 首次支付用户数 */
    @JsonProperty("first_pay_num")
    private String firstPayNum;
    /** 微信小游戏ROI1 */
    @JsonProperty("wechat_game_roi1")
    private String wechatGameRoi1;
    /** 留存3激活数 */
    @JsonProperty("convert_retention_3")
    private String convertRetention3;
    /** 留存4激活数 */
    @JsonProperty("convert_retention_4")
    private String convertRetention4;
    /** 留存5激活数 */
    @JsonProperty("convert_retention_5")
    private String convertRetention5;
    /** 留存6激活数 */
    @JsonProperty("convert_retention_6")
    private String convertRetention6;
    /** 留存7激活数 */
    @JsonProperty("convert_retention_7")
    private String convertRetention7;
    /** 留存3激活率 */
    @JsonProperty("convert_retention_3_rate")
    private String convertRetention3Rate;
    /** 留存4激活率 */
    @JsonProperty("convert_retention_4_rate")
    private String convertRetention4Rate;
    /** 留存5激活率 */
    @JsonProperty("convert_retention_5_rate")
    private String convertRetention5Rate;
    /** 留存6激活率 */
    @JsonProperty("convert_retention_6_rate")
    private String convertRetention6Rate;
    /** 留存7激活率 */
    @JsonProperty("convert_retention_7_rate")
    private String convertRetention7Rate;
    /** 小于7天留存数 */
    @JsonProperty("lt7")
    private String lt7;
    /** 小于7天留存率 */
    @JsonProperty("lt7_rate")
    private String lt7Rate;
    /** 注册后支付激活率 */
    @JsonProperty("register_app_pay_rate")
    private String registerAppPayRate;
    /** 预约人数 */
    @JsonProperty("book_nums")
    private String bookNums;
    /** 取消预约人数 */
    @JsonProperty("cancel_book_nums")
    private String cancelBookNums;
    /** 预约下载人数 */
    @JsonProperty("book_download_nums")
    private String bookDownloadNums;
    /** ROI14 */
    @JsonProperty("roi14")
    private String roi14;
    /** LTV14 */
    @JsonProperty("ltv14")
    private String ltv14;
    /** 类目名称 */
    @JsonProperty("cate_name")
    private String cateName;
    /** 二级行业名称 */
    @JsonProperty("sub_cate_name")
    private String subCateName;
    /** 三级行业名称 */
    @JsonProperty("third_cate_name")
    private String thirdCateName;
    /** 快应用关键行为转化率 */
    @JsonProperty("quick_app_act_rate")
    private String quickAppActRate;
    /** 快应用变现ROI1 */
    @JsonProperty("assign_qapp_cash_ltv1_pay_roi1")
    private String assignQappCashLtv1PayRoi1;
    /** 快应用变现LTV1 */
    @JsonProperty("assign_qapp_cash_ltv1_pay")
    private String assignQappCashLtv1Pay;
    /** deeplink回传拉活转化率 */
    @JsonProperty("convert_dp_rate")
    private String convertDpRate;
    /** deeplink应用内下单转化率 */
    @JsonProperty("dp_app_order_rate")
    private String dpAppOrderRate;
    /** 应用付费金额 */
    @JsonProperty("convert_pay_cost")
    private String convertPayCost;
    /** 应用ROI */
    @JsonProperty("app_roi")
    private String appRoi;
    /** 每次付费成本 */
    @JsonProperty("convert_per_pay_price")
    private String convertPerPayPrice;
    /** 每次付费转化量 */
    @JsonProperty("convert_per_pay_nums")
    private String convertPerPayNums;
    /** 长留自定义转化量 */
    @JsonProperty("convert_long_retention_nums")
    private String convertLongRetentionNums;
    /** 长留自定义转化成本 */
    @JsonProperty("convert_long_retention_price")
    private String convertLongRetentionPrice;
    /** 游戏关键行为量 */
    @JsonProperty("game_app_act_nums")
    private String gameAppActNums;
    /** 游戏关键行为成本 */
    @JsonProperty("game_app_act_price")
    private String gameAppActPrice;
    /** 深度转化-留存率 */
    @JsonProperty("dp_convert_retention_rate")
    private String dpConvertRetentionRate;
    /** 内购支付LTV1 */
    @JsonProperty("inapp_pay_ltv1_pay")
    private String inappPayLtv1Pay;
    /** 内购支付ROI1 */
    @JsonProperty("inapp_pay_ltv1_pay_roi1")
    private String inappPayLtv1PayRoi1;
    /** 财务完成数 */
    @JsonProperty("finan_comple_nums")
    private String finanCompleNums;
    /** 财务完成金额 */
    @JsonProperty("finan_comple_nums_price")
    private String finanCompleNumsPrice;
    /** 财务完成-应用内信贷激活率 */
    @JsonProperty("finan_comple_convert_app_credit_rate")
    private String finanCompleConvertAppCreditRate;
    /** 激活率 */
    @JsonProperty("convert_active_rate")
    private String convertActiveRate;
    /** 快应用操作关键行为-数*价 */
    @JsonProperty("qapp_os_key_act_nums_price")
    private String qappOsKeyActNumsPrice;
    /** 快应用操作关键行为-数 */
    @JsonProperty("qapp_os_key_act_nums")
    private String qappOsKeyActNums;
    /** 内购支付成本 */
    @JsonProperty("inapp_pay_cost")
    private String inappPayCost;
    /** 应用操作关键行为数 */
    @JsonProperty("app_key_act_nums")
    private String appKeyActNums;
    /** 应用操作关键行为-数*价 */
    @JsonProperty("app_key_act_nums_price")
    private String appKeyActNumsPrice;
    /** ocpc类型ID */
    @JsonProperty("ocpc_type")
    private String ocpcType;
    /** ocpc类型名称 */
    @JsonProperty("ocpc_type_name")
    private String ocpcTypeName;
    /** 深度ocpc类型ID */
    @JsonProperty("deep_ocpc_type")
    private String deepOcpcType;
    /** 深度ocpc类型名称 */
    @JsonProperty("deep_ocpc_type_name")
    private String deepOcpcTypeName;
    /** 浅层转化量 */
    @JsonProperty("first_cnvt_nums")
    private String firstCnvtNums;
    /** 深层转化量 */
    @JsonProperty("deep_cnvt_nums")
    private String deepCnvtNums;
    /** 浅层转化成本 */
    @JsonProperty("first_cnvt_value")
    private String firstCnvtValue;
    /** 深层转化成本 */
    @JsonProperty("deep_cnvt_value")
    private String deepCnvtValue;
    /** 分成后变现ltv7 */
    @JsonProperty("assign_ad_ltv7_pay")
    private String assignAdLtv7Pay;
}
