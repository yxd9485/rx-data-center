package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.OcpxDeductionInfo;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/2/10 10:56
 */
public interface OcpxDeductionInfoPersistService {

    int insertSelective(OcpxDeductionInfo ocpxDeductionInfo);
}
