package com.rxzh.data.persist.service.impl;

import com.rxzh.data.persist.dao.rx.data.mapper.AmountTransformConversionMapper;
import com.rxzh.data.persist.dao.rx.data.model.AmountTransformConversion;
import com.rxzh.data.persist.dao.rx.data.model.AmountTransformConversionExample;
import com.rxzh.data.persist.service.AmountTransformConversionPersistService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service("amountTransformConversionService")
@RequiredArgsConstructor
public class AmountTransformConversionPersistServiceImpl implements AmountTransformConversionPersistService {

    private final AmountTransformConversionMapper amountTransformConversionMapper;

    @Override
    public int deleteByAmountId(Integer amountId){
        AmountTransformConversionExample example = new AmountTransformConversionExample();
        example.createCriteria().andAmountIdEqualTo(amountId);
        return amountTransformConversionMapper.deleteByExample(example);
    }

    @Override
    public int insertSelective(AmountTransformConversion po){
        return amountTransformConversionMapper.insertSelective(po);
    }

}
