package com.rxzh.data.dto.honor;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/5/23 18:47
 */
@Data
public class HonorCustomerRes implements Serializable {

    private String enterpriseName;
    private String advertiserId;
    private String userId;
    private Integer accountType;
    private Integer bindStatus;
    private Integer accountStatus;
    private String createDateTime;
    private BigDecimal accountCostToday;
    private BigDecimal cashBalance;
    private BigDecimal inventedBalance;
    private BigDecimal rebateBalance;
    private String authorizeBegin;
    private String authorizeEnd;
    private String alias;
    private String customerId;
    private BigDecimal creditBalance;
    private String operationName;
    private String agencyAdvertiserId;
    private String agencyEnterpriseName;
    private Integer agencyAccountType;
    private String industryName;
}
