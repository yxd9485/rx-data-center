package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.CrowdPackPushDetail;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/6/11 13:23
 */
public interface CrowdPackPushDetailPersistService {

    int insertSelective(CrowdPackPushDetail record);

}
