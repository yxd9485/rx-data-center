package com.rxzh.data.manage.util;

public class OcpxRtaConstant {

    /**
     * 媒体
     */
    public static final int CHANNEL_TT = 1;
    public static final int CHANNEL_GDT = 2;
    public static final int CHANNEL_QTT = 3;
    public static final int CHANNEL_VIVO = 4;
    public static final int CHANNEL_KS = 5;
    public static final int CHANNEL_BAIDU = 6;
    public static final int CHANNEL_OPPO = 7;
    public static final int CHANNEL_XIAOMI = 8;

    /**
     * 广告主
     */
    public static final int PRUDUCT_KS = 1;
    public static final int PRUDUCT_MT = 2;
    /**
     * 项目回传地址
     */
    public static final String CALLBACK_DOMAIN = "https://rx.zxmember.com";
    public static final String MEITUAN_CALLBACK_URL = CALLBACK_DOMAIN + "/callback/mtconversion";
    public static final String KS_CALLBACK_URL = CALLBACK_DOMAIN + "/callback/conversion";

    /**
     * 曝光、点击上报地址
     */
    public static final String MEITUAN_CLICK_MONITOR_URL = "https://apimobile.meituan.com/prom/v2/verify?source=__SOURCE__&app=group&coderesp=true&mt_channel=meituanunion";

    public static final String KS_CLICK_MONITOR_URL = "https://promotion-partner.kuaishou.com/rest/n/promotion/c?adid=";

    public static final String KS_DP_IMPRESSION_MONITOR_URL = "https://promotion-partner.kuaishou.com/rest/n/promotion/impression?adid=";
    public static final String KS_DP_CLICK_MONITOR_URL = "https://promotion-partner.kuaishou.com/rest/n/promotion/p?adid=";


}
