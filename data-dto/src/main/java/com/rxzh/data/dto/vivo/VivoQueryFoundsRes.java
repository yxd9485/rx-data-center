package com.rxzh.data.dto.vivo;

import java.io.Serializable;
import java.util.List;

import lombok.Data;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/19 12:46
 */
@Data
public class VivoQueryFoundsRes implements Serializable {

    private Integer code;
    private String message;
    private VivoQueryFoundData data;


    @Data
    public static class VivoQueryFoundData {
        private List<VivoFinanceIterm> list;
        private VivoFinancePageInfo pageInfo;
    }

    @Data
    public static class VivoFinancePageInfo {
        private int pageIndex;
        private int pageSize;
        private int pageCount;
        private Integer rowCount;
    }

    @Data
    public static class VivoFinanceIterm {
        private static final long serialVersionUID = 1L;

        private Long date;
        private String accountType;
        private Long income;
        private Long expense;
        private Long balance;
    }
}
