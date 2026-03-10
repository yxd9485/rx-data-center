package com.rxzh.data.dto.vivo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import lombok.Data;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/22 17:08
 */
@Data
public class AdvertisingReportRes implements Serializable {

    private Integer code;

    private String message;

    private AdvertisingReport data;

    @Data
    public static class AdvertisingReport implements Serializable {
        private String lastId;

        private List<AdvertisingReportItem> items;
    }


    @Data
    public static class AdvertisingReportItem implements Serializable {
        private static final long serialVersionUID = 1L;


        /** 计划ID */
        private Long campaignId;

        /** 计划名称 */
        private String campaignName;

        /** 推广计划类型 */
        private Integer mediaType;

        /** 广告组ID */
        private Long groupId;

        /** 广告组名称 */
        private String groupName;

        /** 广告ID */
        private Long advertisementId;

        /** 广告名称 */
        private String advertisementName;

        /** 创意ID */
        private Long creativeId;

        /** 广告位类型，详见【附录-广告位枚举（广告报表）】 */
        private Integer placeType;

        /** 包名 */
        private String appPackage;

        /** 转化类型，详见【附录-广告组转化目标类型】 */
        private Integer cvType;

        /** 上报时间,按天维度查询时返回，例如:20200824 */
        private String reportDate;

        /** 上报时间按小时维度查询时返回, 例如:2020-06-28 11:00:00 */
        private String reportTime;

        /** 广告主ID */
        private String advertiserId;

        /** 曝光量 */
        private Long showCount;

        /** 点击量 */
        private Long clickCount;

        /** 下载量 */
        private Long downloadCount;

        /** 花费 */
        private BigDecimal spent;

        /** 新增激活数 */
        private Long activateCount;

        /** 游戏注册量 */
        private Long registerCount;

        /** 表单提交量 */
        private Long formsubmitCount;

        /** 普通激活数 */
        private Long normalActivateCount;

        /** 自定义激活数 */
        private Long backActivateCount;

        /** 自定义注册量 */
        private Long backRegisterCount;

        /** 加桌数 */
        private Long addDesktopCount;

        /** 自定义次留数 */
        private Long customRetainCount;

        /** 游戏付费数 */
        private Long gamePayCount;

        /** 自定义付费数 - 7日去重(按转化时间) */
        private Long customPayCount;

        /** 自定义拉活 */
        private Long reactivation;

        /** 网页购买 */
        private Long webPay;

        /** 游戏预约数 */
        private Long gameAppointment;

        /** 按钮点击量 */
        private Long buttonClick;

        /** 快应用付费数 */
        private Long fastappPay;

        /** 个性化事件数 */
        private Long personalizedEvents;

        /** 新增激活数(按计费时间) */
        private Long activateC;

        /** 自定义激活数(按计费时间) */
        private Long backActivateC;

        /** 游戏注册量(按计费时间) */
        private Long registerC;

        /** 自定义注册量(按计费时间) */
        private Long backRegisterC;

        /** 加桌数(按计费时间) */
        private Long addDesktopC;

        /** 下载数(按计费时间) */
        private Long cDownloadCount=0L;

        /** 自定义次留数(按计费时间) */
        private Long customRetainC;

        /** 游戏付费数(按计费时间) */
        private Long gamePayC;

        /** 自定义付费数 - 7日去重(按计费时间) */
        private Long customPayC;

        /** 自定义拉活(按计费时间) */
        private Long reactivationC;

        /** 游戏预约数(按计费时间) */
        private Long gameAppointmentC;

        /** 首日回收金额 - 广告变现(按计费时间) */
        private Long firstDayRecoveryAdMonetizationC;

        /** 累计回收金额 - 广告变现(按计费时间) */
        private Long totalRecoveryAdMonetizationC;

        /** 首日回收金额 - 充值付费(按计费时间) */
        private Long firstDayRecoveryPaidRechargeC;

        /** 累计回收金额 - 充值付费(按计费时间) */
        private Long totalRecoveryPaidRechargeC;

        /** 快应用付费数(按计费时间) */
        private Long cFastappPay=0L;

        /** 个性化事件数(按计费时间) */
        private Long cPersonalizedEvents=0L;

        /** 普通激活数(按计费时间) */
        private Long cNormalActivateCount=0L;

        /** 自定义授信数(按计费时间) */
        private Long cCreditCount=0L;

        /** 安装完成数(按计费时间) */
        private Long cInstallDoneCount=0L;

        /** 微信小游戏注册数(按计费时间) */
        private Long wechatgameRegisterC;

        /** 微信小游戏付费数(按计费时间) */
        private Long wechatgamePayC;

        /** 拉活自定义次留数(按计费时间) */
        private Long cReactivationRetentionCount=0L;

        /** 自定义授信数(按转化时间) */
        private Long creditCount;

        /** 安装完成数(按转化时间) */
        private Long installDoneCount;

        /** 微信小游戏注册数(按转化时间) */
        private Long wechatgameRegisterCount;

        /** 微信小游戏付费数(按转化时间) */
        private Long wechatgamePayCount;

        /** 拉活自定义次留数(按转化时间) */
        private Long reactivationRetentionCount;

        /** 日历预约数(按转化时间) */
        private Long reserveCount;

        /** 微信 - 识别二维码数 */
        private Long identifyCodeCount;

        /** 微信 - 添加微信数 */
        private Long addWechatMpaCount;

        /** 微信 - 用户首次消息数 */
        private Long dialogueMpaCount;

        /** 有效咨询数 */
        private Long oneDialogueCount;

        /** 游戏首日首次付费 */
        private Long firstDayRecoveryPaidCount;

        /** 目标用户量(按转化时间) */
        private Long taCount;

        /** 目标用户量(按计费时间) */
        private Long cTaCount=0L;

        /** 应用付费次数(按转化时间) */
        private Long payOneTimeCount;

        /** 应用付费次数(按计费时间) */
        private Long cPayOneTimeCount=0L;

        /** 应用付费金额(按转化时间) 单位为毫分（千分之一分），1元 = 100000毫分 */
        private Long payOneTimeAmount;

        /** 应用付费金额(按计费时间) 单位为毫分（千分之一分），1元 = 100000毫分 */
        private Long cPayOneTimeAmount=0L;

        /** 自定义付费数 - 首日去重(按转化时间) */
        private Long customPayTdDedupCount;

        /** 自定义付费数 - 首日去重(按计费时间) */
        private Long customPayTdDedupC;

    }
}
