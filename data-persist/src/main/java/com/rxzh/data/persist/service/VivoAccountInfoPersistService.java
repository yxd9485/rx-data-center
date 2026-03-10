package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.VivoAccountInfo;
import com.rxzh.data.persist.dao.rx.data.model.VivoAccountInfoWithBLOBs;

import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/2/18 10:48
 */
public interface VivoAccountInfoPersistService {

    int insertSelective(VivoAccountInfoWithBLOBs record);

    List<VivoAccountInfo> selectByLevel(Integer level);

    int updateByPrimaryKeySelective(VivoAccountInfoWithBLOBs record);

    VivoAccountInfoWithBLOBs queryByUuid(String uuid,Integer level);

    List<VivoAccountInfoWithBLOBs> queryByUuidListAndLevel(List<String> uuidList, Integer level);

    List<VivoAccountInfoWithBLOBs> queryByParentId(String parentId);

    String queryToken(String uuid);

}
