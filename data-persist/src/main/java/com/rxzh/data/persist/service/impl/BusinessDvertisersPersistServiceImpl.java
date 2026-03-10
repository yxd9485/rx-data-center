package com.rxzh.data.persist.service.impl;

import com.rxzh.data.persist.dao.rx.data.mapper.BusinessDvertisersConfigMapper;
import com.rxzh.data.persist.dao.rx.data.model.BusinessDvertisersConfig;
import com.rxzh.data.persist.dao.rx.data.model.BusinessDvertisersConfigExample;
import com.rxzh.data.persist.service.BusinessDvertisersPersistService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/14 17:21
 */
@Service("businessDvertisersPersistService")
public class BusinessDvertisersPersistServiceImpl implements BusinessDvertisersPersistService {

    @Resource
    private BusinessDvertisersConfigMapper businessDvertisersConfigMapper;


    @Override
    public List<BusinessDvertisersConfig> queryAdvertiserJc(String advertiserJc) {
        BusinessDvertisersConfigExample businessDvertisersConfigExample = new BusinessDvertisersConfigExample();
        BusinessDvertisersConfigExample.Criteria criteria = businessDvertisersConfigExample.createCriteria();
        criteria.andAdvertisersJcEqualTo(advertiserJc);
        return businessDvertisersConfigMapper.selectByExample(businessDvertisersConfigExample);
    }
}
