package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.GdtAccountInfo;

import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/2/28 10:43
 */
public interface GdtAccountInfoPersistService {

    int insertSelective(GdtAccountInfo record);

    GdtAccountInfo selectByAccountId(String parentId,Long accountId);

    GdtAccountInfo selectByAccountId(Long accountId);

    int updateByPrimaryKeySelective(GdtAccountInfo record);

    List<GdtAccountInfo> queryByParentId(String parentId);



}
