package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.JlAccountInfo;

import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/2/24 18:53
 */
public interface JlAccountInfoPersistService {

    int insertSelective(JlAccountInfo record);

    JlAccountInfo queryByPa(String parentId,Long accId,Long advId);

    List<JlAccountInfo> queryByParentId(String parentId);

    int updateByPrimaryKeySelective(JlAccountInfo record);


}
