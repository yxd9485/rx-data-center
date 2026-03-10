package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.VivoSecondfinanceLog;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/2/21 17:58
 */
public interface VivoSecondfinanceLogPersistService {
    int insertSelective(VivoSecondfinanceLog record);

}
