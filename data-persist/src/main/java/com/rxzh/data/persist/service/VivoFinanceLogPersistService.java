package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.VivoFinanceLog;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/2/19 11:58
 */
public interface VivoFinanceLogPersistService {

    int insertSelective(VivoFinanceLog record);

}
