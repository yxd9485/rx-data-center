package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.RtaCombinedInfoWithBLOBs;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/1/23 17:05
 */
public interface RtaCombinedInfoPersistService {

    RtaCombinedInfoWithBLOBs queryReqId(String reqId);

    int insertSelective(RtaCombinedInfoWithBLOBs record);
}
