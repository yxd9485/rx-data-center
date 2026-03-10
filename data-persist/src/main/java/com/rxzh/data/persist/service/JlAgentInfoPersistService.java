package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.JlAgentInfoWithBLOBs;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/2/25 11:49
 */
public interface JlAgentInfoPersistService {

    int insertSelective(JlAgentInfoWithBLOBs record);

    JlAgentInfoWithBLOBs queryByAgentId(Long advertiserId, Long firstAgentCompanyId, Long firstAgentId);

    int updateByPrimaryKeySelective(JlAgentInfoWithBLOBs record);

}
