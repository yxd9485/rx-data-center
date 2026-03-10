package com.rxzh.data.dto.vivo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import lombok.Data;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/19 12:56
 */
@Data
public class VivoQueryTransfersRes implements Serializable {

    private Integer code;
    private String message;
    private VivoQueryTran data;

    @Data
    public static class VivoQueryTran {
        private VivoQueryTranPageInfo pageInfo;
        private List<VivoQueryTranItem> list;
    }

    @Data
    public static class VivoQueryTranPageInfo {
        private Integer pageCount;
        private Integer pageIndex;
        private Integer pageSize;
        private Integer rowCount;
    }

    @Data
    public static class VivoQueryTranItem {
        private static final long serialVersionUID = 1L;

        private Integer amountType;
        private Long accountId;
        private String companyName;
        private String name;
        private BigDecimal transferAmount;
        private String transferType;
        private Integer mediaType;
        private Long applyTime;
        private Integer status;
    }



}
