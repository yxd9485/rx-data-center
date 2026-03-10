package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.HonorAccountInfo;

import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/5/23 19:37
 */
public interface HonorAccountInfoPersistService {

    int insertSelective(HonorAccountInfo honorAccountInfo);

    HonorAccountInfo queryByAdvertiserId(String advertiserId);

    int updateByPrimaryKeySelective(HonorAccountInfo record);

    List<HonorAccountInfo> queryByParentId(String parentId);





}
