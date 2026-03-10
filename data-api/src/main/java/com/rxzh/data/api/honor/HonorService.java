package com.rxzh.data.api.honor;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/5/13 17:52
 */
public interface HonorService {

    void queryToken();

    void queryCustomer();

    void queryReport(String type);
}
