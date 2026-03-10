package com.rxzh.data.persist.service;

import com.rxzh.data.persist.dao.rx.data.model.AmountTransformConversion;

public interface AmountTransformConversionPersistService {
    int deleteByAmountId(Integer amountId);

    int insertSelective(AmountTransformConversion po);
}
