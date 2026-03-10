package com.rxzh.data.manage.enums;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/3/5 10:06
 */
public enum GdtFundTypeEnum {
    FUND_TYPE_CASH("现金账户，默认开通，支持线上自助充值"),
    FUND_TYPE_GIFT("赠送账户，默认开通"),
    FUND_TYPE_SHARED("分成账户，默认开通"),
    FUND_TYPE_BANK("专用现金账户，线下银行转账后自动开通"),
    FUND_TYPE_CREDIT_ROLL("竞价信用账户，仅对部分客户开放"),
    FUND_TYPE_CREDIT_TEMPORARY("竞价临时信用账户，仅对部分客户开放"),
    FUND_TYPE_COMPENSATE_VIRTUAL("补偿虚拟金账户，仅对部分客户开放"),
    FUND_TYPE_INTERNAL_QUOTA("内部领用金，仅对部分客户开放"),
    FUND_TYPE_TEST_VIRTUAL("测试虚拟金账户，仅对部分客户开放"),
    FUND_TYPE_TCC_GIFT("TCC 赠送虚拟金账户，仅对部分客户开放"),
    FUND_TYPE_UNSUPPORTED("不支持"),
    FUND_TYPE_CONTRACT_CREDIT("合约信用账户"),
    FUND_TYPE_SPECIAL_GIFT("专用账户，不支持回划给服务商转账"),
    FUND_TYPE_MP_GAME_DEVELOPER_WORKING_FUND("微信小游戏内购快周转，不支持回划给服务商转账，不支持同商务管家下子客间转账"),
    FUND_TYPE_MP_GAME_DEVELOPER_GIFT("微信小游戏内购赠送金，不支持回划给服务商转账，不支持同商务管家下子客间转账"),
    FUND_TYPE_FLOW_SOURCE_AD_FUND("流量主广告金，不支持回划给服务商转账，不支持同商务管家下子客间转账"),
    FUND_TYPE_ANDROID_ORIENTED_GIFT("安卓定向赠送金，不支持回划给服务商转账，不支持同商务管家下子客间转账"),
    FUND_TYPE_LOCATION_PROMOTION_REWARDS("附近推激励金，不支持回划给服务商转账，不支持同商务管家下子客间转账"),
    FUND_TYPE_GIFT_RESTRICT("微信专用小游戏抵用金，仅对部分客户开放"),
    FUND_TYPE_DEBT_FIXED("微信专用竞价合约混用滚动信用账"),
    FUND_TYPE_DEBT_TEMP("微信专用竞价合约混用临时信用账户"),
    FUND_TYPE_SHORT_PLAY_GIFT("短剧内购赠送金资金账户"),
    FUND_TYPE_SHORT_PLAY_PUBLISHER_GIFT("短剧流量主赠送金资金账户"),
    FUND_TYPE_GAME_CHARGE_INDIRECT_REWARDS_GIFT("小游戏转充激励金资金账户"),
    FUND_TYPE_GAME_CHARGE_DIRECT_REWARDS_GIFT("小游戏直接激励金资金账户");

    private final String description;

    GdtFundTypeEnum(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
