package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.JlGgzRecord;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/2/25 17:32
 */
public interface JlGgzRecordPersistService {

    int insertSelective(JlGgzRecord record);

    JlGgzRecord selectByExample(String dayTime,Long advertiserId);

    int updateByPrimaryKeySelective(JlGgzRecord record);



}
