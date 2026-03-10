package com.rxzh.data.dto.guangdiantong;

import java.io.Serializable;
import java.util.List;

import lombok.Data;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/3 19:45
 */
@Data
public class GdtWalletRes implements Serializable {

    private int code;
    private String message;
    private String messageCn;
    private WalletData data;

    @Data
    public static class WalletData {
        private WalletInfoItem walletInfo;
    }

    @Data
    public static class WalletInfoItem {
        private long walletId;
        private String walletName;
        private long balance;
        private long agencyId;
        private String agencyName;
        private long mdmId;
        private String mdmName;
        private List<String> tagList;
        private int bindAdvertiserCnt;
        private List<Long> bindingAccountList;
    }



}
