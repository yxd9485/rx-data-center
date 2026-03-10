package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.VivoAdvEffect;

import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/2/22 17:23
 */
public interface VivoAdvEffectPersistService {

    int insertSelective(VivoAdvEffect record);

    int updateByPrimaryKeySelective(VivoAdvEffect record);


    VivoAdvEffect queryByTimeAndAccountId(String time,String advertiserId);

    List<VivoAdvEffect> queryByTimeAndAccountId(String time,String endTime, String advertiserId);

}
