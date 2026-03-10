package com.rxzh.data.dto.kuaishou;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/11 14:41
 */
@Data
public class ReportRes implements Serializable {

    private int code;
    private String message;
    private String requestId;
    private Report data;

    @Data
    public static class Report {
        private boolean empty;
        private Integer totalCount;
        private List<KsReportItem> details;
    }

    @Data
    public static class KsReportItem {
        private Integer id;
        private String advertiserId;
        private String statDate;
        private BigDecimal charge;
        private Integer show;
        private Integer aclick;
        private Integer bclick;
        private Integer share;
        private Integer comment;
        private Integer like;
        private Integer follow;
        private Integer report;
        private Integer block;
        private Integer negative;
        private Integer activation;
        private Integer submit;
        private Integer adPhotoPlayed10s;
        private Integer adPhotoPlayed2s;
        private Integer adPhotoPlayed75percent;
        private Integer cancelLike;
        private BigDecimal clickConversionRatio;
        private BigDecimal conversionCost;
        private BigDecimal conversionCostByImpression7d;
        private Integer conversionNum;
        private Integer conversionNumByImpression7d;
        private BigDecimal conversionNumCost;
        private BigDecimal conversionRatio;
        private BigDecimal conversionRatioByImpression7d;
        private BigDecimal deepConversionCost;
        private BigDecimal deepConversionCostByImpression7d;
        private Integer deepConversionNum;
        private Integer deepConversionNumByImpression7d;
        private BigDecimal deepConversionRatio;
        private BigDecimal deepConversionRatioByImpression7d;
        private BigDecimal downloadCompletedCost;
        private BigDecimal downloadCompletedRatio;
        private BigDecimal downloadConversionRatio;
        private Integer downloadInstalled;
        private BigDecimal downloadStartedCost;
        private BigDecimal downloadStartedRatio;
        private Integer event24hStay;
        private Integer event24hStayByConversion;
        private BigDecimal event24hStayByConversionCost;
        private BigDecimal event24hStayByConversionRatio;
        private BigDecimal event24hStayCost;
        private BigDecimal event24hStayRatio;
        private Integer eventAdWatch10Times;
        private BigDecimal eventAdWatch10TimesCost;
        private BigDecimal eventAdWatch10TimesRatio;
        private Integer eventAdWatch20Times;
        private BigDecimal eventAdWatch20TimesCost;
        private BigDecimal eventAdWatch20TimesRatio;
        private Integer eventAdWatch5Times;
        private BigDecimal eventAdWatch5TimesCost;
        private BigDecimal eventAdWatch5TimesRatio;
        private Integer eventAudition;
        private Integer eventConsultationValidRetained;
        private BigDecimal eventConsultationValidRetainedCost;
        private BigDecimal eventConsultationValidRetainedRatio;
        private BigDecimal eventConversionClickCost;
        private BigDecimal eventConversionClickRatio;
        private Integer eventCreditGrantFirstDayApp;
        private BigDecimal eventCreditGrantFirstDayAppCost;
        private BigDecimal eventCreditGrantFirstDayAppRatio;
        private Integer eventCreditGrantFirstDayLandingPage;
        private BigDecimal eventCreditGrantFirstDayLandingPageCost;
        private BigDecimal eventCreditGrantFirstDayLandingPageRatio;
        private Integer eventFiveDayStayByConversion;
        private BigDecimal eventFiveDayStayByConversionCost;
        private BigDecimal eventFiveDayStayByConversionRatio;
        private Integer eventFourDayStayByConversion;
        private BigDecimal eventFourDayStayByConversionCost;
        private BigDecimal eventFourDayStayByConversionRatio;
        private Integer eventMakingCalls;
        private BigDecimal eventMakingCallsCost;
        private BigDecimal eventMakingCallsRatio;
        private BigDecimal eventPayPurchaseAmountOneDay;
        private BigDecimal eventPayPurchaseAmountOneDayByConversion;
        private BigDecimal eventPayPurchaseAmountOneDayByConversionRoi;
        private BigDecimal eventPayPurchaseAmountOneDayRoi;
        private BigDecimal eventPayPurchaseAmountThreeDayByConversion;
        private BigDecimal eventPayPurchaseAmountThreeDayByConversionRoi;
        private BigDecimal eventPayPurchaseAmountWeekByConversion;
        private BigDecimal eventPayPurchaseAmountWeekByConversionRoi;
        private Integer eventPayWeekByConversion;
        private BigDecimal eventPayWeekByConversionCost;
        private BigDecimal eventPayWeightedPurchaseAmount;
        private BigDecimal eventPayWeightedPurchaseAmountFirstDay;
        private Integer eventPreComponentConsultationValidRetained;
        private Integer eventSixDayStayByConversion;
        private BigDecimal eventSixDayStayByConversionCost;
        private BigDecimal eventSixDayStayByConversionRatio;
        private Integer eventThreeDayStayByConversion;
        private BigDecimal eventThreeDayStayByConversionCost;
        private BigDecimal eventThreeDayStayByConversionRatio;
        private Integer eventTwoDayStayByConversion;
        private BigDecimal eventTwoDayStayByConversionCost;
        private BigDecimal eventTwoDayStayByConversionRatio;
        private Integer eventWechatQrCodeLinkClick;
        private Integer eventWeekStayByConversion;
        private BigDecimal eventWeekStayByConversionCost;
        private BigDecimal eventWeekStayByConversionRatio;
        private BigDecimal eventWeekStayCost;
        private BigDecimal eventWeekStayRatio;
        private Integer liveEventGoodsView;
        private Integer livePlayed3s;
        private Integer playedEnd;
        private Integer playedFiveSeconds;
        private Integer playedNum;
        private Integer playedThreeSeconds;
        private String adScene;
        private String adScene2; // 由于有两个 ad_scene 相关字段，这里命名为 adScene2 避免冲突
        private String placementType;
        private Integer cancelFollow;
        private Integer downloadStarted;
        private Integer downloadCompleted;
        private Integer statHour;
        private Integer photoClick;
        private BigDecimal photoClickRatio;
        private BigDecimal actionRatio;
        private BigDecimal impression1kCost;
        private BigDecimal photoClickCost;
        private BigDecimal click1kCost;
        private BigDecimal actionCost;
        private Integer eventPayFirstDay;
        private BigDecimal eventPayPurchaseAmountFirstDay;
        private BigDecimal eventPayFirstDayRoi;
        private Integer eventPay;
        private BigDecimal eventPayPurchaseAmount;
        private BigDecimal eventPayPurchaseAmount30DayByConversion;
        private BigDecimal eventPayPurchaseAmount30DayByConversionRoi;
        private BigDecimal eventPayRoi;
        private Integer eventRegister;
        private BigDecimal eventRegisterCost;
        private BigDecimal eventRegisterRatio;
        private Integer eventJinJianApp;
        private BigDecimal eventJinJianAppCost;
        private Integer eventCreditGrantApp;
        private BigDecimal eventCreditGrantAppCost;
        private BigDecimal eventCreditGrantAppRatio;
        private Integer eventOrderPaid;
        private BigDecimal eventOrderPaidPurchaseAmount;
        private BigDecimal eventOrderPaidCost;
        private Integer formCount;
        private BigDecimal formCost;
        private BigDecimal formActionRatio;
    }
}
