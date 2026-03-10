package com.rxzh.data.dto.vivo;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/18 12:45
 */
@Data
public class TwoAccountRes implements Serializable {

    private int code;
    private String message;
    private TwoAccount data;

    @Data
    public static class TwoAccount {
        private static final long serialVersionUID = 1L;

        private String accountName;
        private Integer level;
        private BigDecimal cashBalance;
        private String companyName;
        private String industry;
        private BigDecimal discountBalance;
        private long subaccountReject;
        private long subaccountPass;
        private String uuid;
        private long subaccountReviewing;
    }
}
