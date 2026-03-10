package com.rxzh.data.dto.qutoutiao;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/6 19:50
 */
@Data
public class QttReportRes implements Serializable {
    private int code;
    private QttReportData data;
    private String message;
    private String traceId;

    @Data
    public static class QttReportData {
        private List<RecordItem> list;
        private QttPageInfo pageInfo;
    }

    @Data
    public static class RecordItem {
        private String accountId;
        private String date;
        private Integer click;
        private Integer impression;
        private BigDecimal cashCost;
        private BigDecimal couponCost;
        private Integer apiAppActive;
        private Integer apiAppRegister;
        private Integer nextDayOpen;
        private Integer apiAppStayTwo;
        private Integer apiAppStayThree;
        private Integer apiAppStayFour;
        private Integer apiAppStayFive;
        private Integer apiAppStaySix;
        private Integer apiAppStaySeven;
        private Integer appFirstPay;
        private Integer apiLpSform;
        private Integer apiAppLahuo;
        private Integer apiCopySign;
        private Integer apiAppKeyAction;
        private Integer apiAppRead;
        private Integer apiLdyPayForm;
        private Integer ctSiteForm;
        private Integer siteForm;
        private Integer apiQappAddDesk;
        private Integer apiLdyMpJump;
        private Integer apiLdyYxzx;
        private Integer apiFollowWechat;
        private Integer apiPayInWechat;
        private Integer apiJumpMiniProgram;
        private Integer apiPlayback;
        private Integer apiVideoView;
        private Integer apiRedEnvelope;
        private Integer apiAppOther;
        private Integer apiLpOther;
        private Integer sdkDownloadStart;
        private Integer sdkDownloadFinish;
        private Integer sdkInstallFinish;
        private Integer appstoreDownloadStart;
        private Integer appstoreDownloadFinish;
        private Integer appstoreInstallFinish;
    }

    @Data
    public static class QttPageInfo {
        private int page;
        private int pageSize;
        private int totalNumber;
    }
}
