package com.rxzh.data.dto.juliang;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import lombok.Data;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/25 16:50
 */
@Data
public class JlAdvertiserReportRes implements Serializable {

    private Integer code;

    private String message;

    private AdvertiserReport data;

    @Data
    public static class AdvertiserReport {
        private AdvertiserPageInfo pageInfo;
        private List<AdvertiserReportItem> list;
    }

    @Data
    public static class AdvertiserPageInfo {
        private int totalNumber;
        private int pageSize;
        private int page;
        private int totalPage;
    }
    @Data
    public static class AdvertiserReportItem {
        private Long advertiserId;
        private String statDatetime;
        private String inventory;
        private String creativeMaterialMode;
        private String landingType;
        private String pricing;
        private String imageMode;
        private String provinceName;
        private String cityName;
        private String gender;
        private String age;
        private String platform;
        private String ac;
        private BigDecimal cost;
        private Long show;
        private BigDecimal avgShowCost;
        private Long click;
        private BigDecimal avgClickCost;
        private BigDecimal ctr;
        private Long convert;
        private BigDecimal convertCost;
        private BigDecimal convertRate;
        private Long deepConvert;
        private BigDecimal deepConvertCost;
        private BigDecimal deepConvertRate;
        private Long attributionConvert;
        private BigDecimal attributionConvertCost;
        private Long attributionDeepConvert;
        private BigDecimal attributionDeepConvertCost;
        private Long downloadStart;
        private BigDecimal downloadStartCost;
        private BigDecimal downloadStartRate;
        private Long downloadFinish;
        private BigDecimal downloadFinishCost;
        private BigDecimal downloadFinishRate;
        private Long clickInstall;
        private Long installFinish;
        private BigDecimal installFinishCost;
        private BigDecimal installFinishRate;
        private Long active;
        private BigDecimal activeCost;
        private BigDecimal activeRate;
        private Long register;
        private BigDecimal activeRegisterCost;
        private BigDecimal activeRegisterRate;
        private Long nextDayOpen;
        private BigDecimal nextDayOpenCost;
        private BigDecimal nextDayOpenRate;
        private Long attributionNextDayOpenCnt;
        private BigDecimal attributionNextDayOpenCost;
        private BigDecimal attributionNextDayOpenRate;
        private Long attributionRetention2dCnt;
        private BigDecimal attributionRetention2dCost;
        private BigDecimal attributionRetention2dRate;
        private Long attributionRetention3dCnt;
        private BigDecimal attributionRetention3dCost;
        private BigDecimal attributionRetention3dRate;
        private Long attributionRetention4dCnt;
        private BigDecimal attributionRetention4dCost;
        private BigDecimal attributionRetention4dRate;
        private Long attributionRetention5dCnt;
        private BigDecimal attributionRetention5dCost;
        private BigDecimal attributionRetention5dRate;
        private Long attributionRetention6dCnt;
        private BigDecimal attributionRetention6dCost;
        private BigDecimal attributionRetention6dRate;
        private Long attributionRetention7dCnt;
        private BigDecimal attributionRetention7dCost;
        private BigDecimal attributionRetention7dRate;
        private Long attributionRetention7dSumCnt;
        private BigDecimal attributionRetention7dTotalCost;
        private Long gameAddiction;
        private BigDecimal gameAddictionCost;
        private BigDecimal gameAddictionRate;
        private Long payCount;
        private BigDecimal activePayCost;
        private BigDecimal activePayRate;
        private Long loanCompletion;
        private BigDecimal loanCompletionCost;
        private BigDecimal loanCompletionRate;
        private Long preLoanCredit;
        private BigDecimal preLoanCreditCost;
        private Long loanCredit;
        private BigDecimal loanCreditCost;
        private BigDecimal loanCreditRate;
        private Long inAppUv;
        private Long inAppDetailUv;
        private Long inAppCart;
        private Long inAppPay;
        private Long inAppOrder;
        private Long attributionGamePay7dCount;
        private BigDecimal attributionGamePay7dCost;
        private BigDecimal attributionActivePay7dPerCount;
        private BigDecimal gamePayCost;
        private Long gamePayCount;
        private Long phone;
        private Long form;
        private Long mapSearch;
        private Long button;
        private Long view;
        private Long download;
        private Long qq;
        private Long lottery;
        private Long vote;
        private Long message;
        private Long redirect;
        private Long shopping;
        private Long consult;
        private Long wechat;
        private Long phoneConfirm;
        private Long phoneConnect;
        private Long consultEffective;
        private Long coupon;
        private Long couponSinglePage;
        private Long redirectToShop;
        private Long poiCollect;
        private Long poiAddressClick;
        private Long lubanOrderCnt;
        private BigDecimal lubanOrderStatAmount;
        private BigDecimal lubanOrderRoi;
        private Long lubanLiveEnterCnt;
        private Long liveWatchOneMinuteCount;
        private Long lubanLiveFollowCnt;
        private Long liveFansClubJoinCnt;
        private Long lubanLiveCommentCnt;
        private Long lubanLiveShareCnt;
        private Long lubanLiveGiftCnt;
        private BigDecimal lubanLiveGiftAmount;
        private Long lubanLiveSlidecartClickCnt;
        private Long lubanLiveClickProductCnt;
        private Long lubanLivePayOrderCount;
        private BigDecimal lubanLivePayOrderStatCost;
        private Long liveComponentClickCount;
        private BigDecimal liveComponentClickCost;
        private BigDecimal liveComponentClickRate;
        private Long wechatLoginCount;
        private Long attributionWechatLogin30dCount;
        private BigDecimal wechatLoginCost;
        private BigDecimal attributionWechatLogin30dCost;
        private Long wechatFirstPayCount;
        private Long attributionWechatFirstPay30dCount;
        private BigDecimal wechatFirstPayCost;
        private BigDecimal attributionWechatFirstPay30dCost;
        private BigDecimal wechatFirstPayRate;
        private BigDecimal attributionWechatFirstPay30dRate;
        private BigDecimal wechatPayAmount;
        private BigDecimal attributionWechatPay30dAmount;
        private BigDecimal attributionWechatPay30dRoi;
        private Long phoneEffective;
        private Long totalPlay;
        private Long validPlay;
        private BigDecimal validPlayCost;
        private BigDecimal validPlayRate;
        private Long play25FeedBreak;
        private Long play50FeedBreak;
        private Long play75FeedBreak;
        private Long play100FeedBreak;
        private BigDecimal averagePlayTimePerPlay;
        private BigDecimal playOverRate;
        private BigDecimal wifiPlayRate;
        private Long wifiPlay;
        private Long playDurationSum;
        private Long advancedCreativePhoneClick;
        private Long advancedCreativeCounselClick;
        private Long advancedCreativeFormClick;
        private Long advancedCreativeCouponAddition;
        private Long advancedCreativeFormSubmit;
        private Long cardShow;
        private Long share;
        private Long comment;
        private Long likeA;
        private Long follow;
        private Long homeVisited;
        private Long iesChallengeClick;
        private Long iesMusicClick;
        private Long locationClick;
        private Long messageAction;
        private Long clickLandingPage;
        private Long clickShopwindow;
        private Long clickWebsite;
        private Long clickDownload;
        private Long clickCallDy;
        private Long submitCertificationCount;
        private Long approvalCount;
        private Long firstRentalOrderCount;
        private Long firstOrderCount;
        private Long commuteFirstPayCount;
        private Long attributionActivePayIntraOneDayCount;
        private BigDecimal attributionActivePayIntraOneDayCost;
        private BigDecimal attributionActivePayIntraOneDayRate;
        private BigDecimal attributionActivePayIntraOneDayAmount;
        private BigDecimal attributionActivePayIntraOneDayRoi;
        private BigDecimal attributionMicroGame0dLtv;
        private BigDecimal attributionMicroGame3dLtv;
        private BigDecimal attributionMicroGame7dLtv;
        private BigDecimal attributionMicroGame0dRoi;
        private BigDecimal attributionMicroGame3dRoi;
        private BigDecimal attributionMicroGame7dRoi;
        private BigDecimal attributionGameInAppLtv1day;
        private BigDecimal s;
        private BigDecimal attributionGameInAppLtv7days;
        private BigDecimal attributionGameInAppRoi1day;
        private BigDecimal attributionGameInAppRoi3days;
        private BigDecimal attributionGameInAppRoi5days;
        private BigDecimal attributionGameInAppRoi7days;
        private Long attributionActivePay7dCount;
        private BigDecimal attributionActivePay7dRate;
        private BigDecimal attributionGameInAppLtv2days;
        private BigDecimal attributionGameInAppLtv4days;
        private BigDecimal attributionGameInAppLtv6days;
        private BigDecimal attributionGameInAppLtv8days;
        private BigDecimal attributionGameInAppRoi2days;
        private BigDecimal attributionGameInAppRoi4days;
        private BigDecimal attributionGameInAppRoi6days;
        private BigDecimal attributionGameInAppRoi8days;
        private BigDecimal attributionActivePay7dCost;
        private Long attributionDayActivePayCount;
        private BigDecimal statPayAmount;
        private BigDecimal payAmountRoi;
        private Long customerEffective;
        private BigDecimal statUnionLtv0;
        private BigDecimal statUnionLtv3;
        private BigDecimal statUnionLtv7;
        private BigDecimal unionRoi0;
        private BigDecimal unionRoi3;
        private BigDecimal unionRoi7;
    }
}
