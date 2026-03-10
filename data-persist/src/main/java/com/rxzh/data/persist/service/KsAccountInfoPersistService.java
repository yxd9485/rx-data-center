package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.KsAccountInfo;

import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/3/10 19:08
 */
public interface KsAccountInfoPersistService {

    int insertSelective(KsAccountInfo record);

    int updateByPrimaryKeySelective(KsAccountInfo record);

    KsAccountInfo queryByParAccount(String parentId,Long advertiserId);

    List<KsAccountInfo> queryByParentId(String parentId);


}
