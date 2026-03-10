package com.rxzh.data.api.base;

import com.rxzh.data.persist.dao.rx.data.model.AmountInfo;
import com.rxzh.data.persist.dao.rx.data.model.AmountTransformConversion;

import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/3/19 17:17
 */
public interface BaseService {

    void mediaStatistics();

    void amountInfoBuild(AmountInfo amountInfo, List<AmountTransformConversion> amountTransformConversionList);

}
