package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.JlConfig;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/2/24 16:41
 */
public interface JlConfigPersistService {

    int insertSelective(JlConfig record);

    JlConfig queryAdvertiserId(String parentId, Long advertiserId);

    int updateByPrimaryKeySelective(JlConfig record);


}
