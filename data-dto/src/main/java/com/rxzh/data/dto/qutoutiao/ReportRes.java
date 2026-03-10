package com.rxzh.data.dto.qutoutiao;

import java.io.Serializable;
import java.util.List;

import lombok.Data;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/12 17:47
 */
@Data
public class ReportRes implements Serializable {
    private Integer code;
    private ReportData data;
    private String message;
    private String trace_id;

    @Data
    public static class ReportData {
        private List<ReportItem> list;
        private ReportPageInfo page_info;
    }

    @Data
    public static class ReportItem {
        private String account_id;
        private String adgroup_id;
        private String adgroup_name;
        private String adslot;
        private Integer api_app_active;
        private Integer api_app_lahuo;
        private Integer api_app_other;
        private Integer api_app_register;
        private Integer api_copy_sign;
        private Integer api_lp_other;
        private Integer api_lp_sform;
        private Integer app_first_pay;
        private String campaign_id;
        private String campaign_name;
        private String creative_id;
        private String creative_name;
        private String date;
        private Integer impression;
        private Integer js_copywx;
        private Integer js_form_click;
        private Integer load;
        private Integer next_day_open;
        private Integer stay_10;
    }

    @Data
    public static class ReportPageInfo {
        private Integer page;
        private Integer page_size;
        private Integer total_number;
    }
}
