package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.ThirdTokenConfig;

import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/2/11 10:00
 */
public interface ThirdTokenConfigPersistService {

    int insertSelective(ThirdTokenConfig thirdTokenConfig);

    int updateByPrimaryKeySelective(ThirdTokenConfig thirdTokenConfig);

    ThirdTokenConfig selectByPrimaryKey(Integer id);

    List<ThirdTokenConfig> selectByExample(String canlPip);

    ThirdTokenConfig selectByAccount(String canlPip,String uuid);

    ThirdTokenConfig selectByAccountId(String canlPip,String accountId);

    ThirdTokenConfig selectByClientId(String canlPip,String clientId);

    int updateByName(String canlPip,String name,ThirdTokenConfig thirdTokenConfig);




}
