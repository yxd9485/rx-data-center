package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.BusinessDvertisersConfig;

import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/3/14 17:21
 */
public interface BusinessDvertisersPersistService {

    List<BusinessDvertisersConfig> queryAdvertiserJc(String advertiserJc);
}
