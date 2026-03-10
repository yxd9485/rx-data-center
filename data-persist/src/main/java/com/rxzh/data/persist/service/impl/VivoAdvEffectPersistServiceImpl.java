package com.rxzh.data.persist.service.impl;

import com.rxzh.data.persist.dao.rx.data.mapper.VivoAdvEffectMapper;
import com.rxzh.data.persist.dao.rx.data.model.VivoAdvEffect;
import com.rxzh.data.persist.dao.rx.data.model.VivoAdvEffectExample;
import com.rxzh.data.persist.service.VivoAdvEffectPersistService;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/22 17:24
 */
@Service("vivoAdvEffectPersistService")
public class VivoAdvEffectPersistServiceImpl implements VivoAdvEffectPersistService {

    @Resource
    private VivoAdvEffectMapper vivoAdvEffectMapper;

    @Override
    public int insertSelective(VivoAdvEffect record) {
        return vivoAdvEffectMapper.insertSelective(record);
    }

    @Override
    public int updateByPrimaryKeySelective(VivoAdvEffect record) {
        return vivoAdvEffectMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public VivoAdvEffect queryByTimeAndAccountId(String time, String advertiserId) {
        VivoAdvEffectExample vivoAdvEffectExample = new VivoAdvEffectExample();
        VivoAdvEffectExample.Criteria criteria = vivoAdvEffectExample.createCriteria();
        criteria.andReportDateEqualTo(time);
        criteria.andAdvertiserIdEqualTo(advertiserId);
        List<VivoAdvEffect> vivoAdvEffects = vivoAdvEffectMapper.selectByExample(vivoAdvEffectExample);
        if (!CollectionUtils.isEmpty(vivoAdvEffects)) {
            return vivoAdvEffects.get(0);
        }
        return null;
    }

    @Override
    public List<VivoAdvEffect> queryByTimeAndAccountId(String time, String endTime, String advertiserId) {
        VivoAdvEffectExample vivoAdvEffectExample = new VivoAdvEffectExample();
        VivoAdvEffectExample.Criteria criteria = vivoAdvEffectExample.createCriteria();
        criteria.andReportDateBetween(time, endTime);
        criteria.andAdvertiserIdEqualTo(advertiserId);
        return vivoAdvEffectMapper.selectByExample(vivoAdvEffectExample);
    }
}
