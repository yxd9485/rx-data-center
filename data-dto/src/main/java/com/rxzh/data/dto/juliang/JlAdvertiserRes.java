package com.rxzh.data.dto.juliang;

import java.io.Serializable;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/24 16:54
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class JlAdvertiserRes implements Serializable {
    private List<JlAdvertiserIterm> list;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class JlAdvertiserIterm {
        private static final long serialVersionUID = 1L;

        private String accountRole;
        private String accountStringId;
        private long advertiserId;
        private String advertiserName;
        private int advertiserRole;
        private List<String> companyList;
        private boolean isValid;

        public boolean isValid() {
            return isValid;
        }

        public void setValid(boolean valid) {
            isValid = valid;
        }
    }

}
