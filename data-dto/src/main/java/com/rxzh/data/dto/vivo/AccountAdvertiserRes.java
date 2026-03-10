package com.rxzh.data.dto.vivo;

import java.io.Serializable;
import java.util.List;

import lombok.Data;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/18 11:12
 */
@Data
public class AccountAdvertiserRes implements Serializable {

    private int code;
    private String message;
    private AccountAdvertise data;

    @Data
    public static class AccountAdvertise implements Serializable {
        private AccountAdvertisePageInfo pageInfo;
        private List<AccountAdvertiseItem> list;

    }

    @Data
    public static class AccountAdvertisePageInfo implements Serializable {
        private int pageCount;
        private int pageIndex;
        private int pageSize;
        private int rowCount;
    }

    @Data
    public static class AccountAdvertiseItem implements Serializable {
        private String name;
        private String uuid;
        private int status;
    }


}
