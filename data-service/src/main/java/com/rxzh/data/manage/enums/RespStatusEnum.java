package com.rxzh.data.manage.enums;

/**
 * description: 公共业务响应异常<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2024/9/30 13:56
 */
public enum RespStatusEnum {
    /**
     * 成功 0|success
     */
    SUCCESS(0, "success"),

    /**
     * 业务请求通用失败 1|failure
     */
    FAILURE(1, "failure"),


    HTTP_VALID(3,"http fail"),

    /**
     * 请求参数校验不通过失败
     */
    ARGUMENT_NOT_VALID(1000, "method argument not valid"),

    /**
     * 消息转换失败
     */
    MESSAGE_NOT_READABLE(1001, "http message not readable"),
    /**
     * 三方未返回数据
     */
    THIRD_RESP_NOT_DATA(1002,"third no return data"),

    /**
     * 三方校验未通过
     */
    THIRD_RESP_VALID_FAIL(1003,"third valid fail"),

    /**
     * 方法校验异常
     */
    ARGUMENT_NOT_METHOD(1003,"method valid fail"),

    /**
     * 下单校验
     */
    ORDER_PUSH_VALID(1004,"push order fail"),

    /**
     * 关闭订单异常
     */
    CLOSE_ORDER_VALID(1005,"close order fail"),

    /**
     * 红包转账校验
     */
    RED_DEVELOP_VALID(1006,"market fail"),

    /**
     * 分账校验
     */
    DIVIDE_APPLY_VALID(1007,"divide fail"),
    /**
     * 查询分账校验
     */
    QUERY_DIVIDE_APPLY_VALID(1008,"query divide fail"),

    /**
     * 查询用户信息
     */
    QUERY_MEMBER(1009,"query member fail"),

    /**
     * 实名认证
     */
    MULTIPLE_VALID(1010,"auth fail"),

    /**
     * 连连开户
     */
    OPENACCT_VALID(1011,"openacct fail"),

    /**
     * 连连开户回调
     */
    OPENACCT_CALLBACK_VALID(1012,"openacct callback fail"),

    /**
     * 创单异常
     */
    TRADE_CREATE(1013,"trade create fail"),

    /**
     * 创单回调
     */
    CALLBACK_TRADE_CREATE(1014,"callback trade create fail"),
    /**
     * 密码验证
     */
    PWD_VALID(1015,"pwd fail"),

    /**
     * 连连银行卡支付
     */
    BANK_CARD(1016,"payment fail"),

    /**
     * 钱包支付失败
     */
    PAY_CREATE(1017,"wallet fail"),

    /**
     * 提现
     */
    DRAWAL_VALID(1018,"drawl fail"),

    /**
     * nft
     */
    NFT_VALID(1019,"nft fail"),

    LIANLIAN_COMMON_VALID(1020,"lian lian common fail"),

    /**
     * 查询订单失败
     */
    QUERY_ORDER_VALID(1021,"query order fail"),

    /**
     * 未授权的访问
     */
    UNAUTHORIZED(9000, "unauthorized"),

    /**
     * 访问异常失败
     */
    EXCEPTION(9001, "exception"),

    VIVO_EXCEPTION(10001,"vivo exception");

    private final Integer value;
    private final String desc;

    RespStatusEnum(Integer value, String desc) {
        this.value = value;
        this.desc = desc;
    }

    public Integer getValue() {
        return value;
    }

    public String getDesc() {
        return desc;
    }
}
