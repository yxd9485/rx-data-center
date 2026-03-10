package com.rxzh.data.persist.service.impl;

import com.rxzh.data.persist.dao.rx.data.mapper.MtExcelDataMapper;
import com.rxzh.data.persist.dao.rx.data.model.MtExcelData;
import com.rxzh.data.persist.dao.rx.data.model.MtExcelDataExample;
import com.rxzh.data.persist.service.MtExcelDataPersistService;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/3/21 15:36
 */
@Service("mtExcelDataPersistService")
public class MtExcelDataPersistServiceImpl implements MtExcelDataPersistService {

    @Resource
    private MtExcelDataMapper mtExcelDataMapper;

    @Override
    public List<MtExcelData> queryByChannelIdTime(String channelId, String time1, String time2) {
        MtExcelDataExample mtExcelDataExample = new MtExcelDataExample();
        MtExcelDataExample.Criteria criteria = mtExcelDataExample.createCriteria();
        criteria.andChannelIdEqualTo(channelId);
        criteria.andCreateDateBetween(time1,time2);
        return mtExcelDataMapper.selectByExample(mtExcelDataExample);
    }

    @Override
    public MtExcelData queryByChannelIdTimeOne(String channelId, String time) {
        MtExcelDataExample mtExcelDataExample = new MtExcelDataExample();
        MtExcelDataExample.Criteria criteria = mtExcelDataExample.createCriteria();
        criteria.andChannelIdEqualTo(channelId);
        criteria.andCreateDateEqualTo(time);
        List<MtExcelData> mtExcelData = mtExcelDataMapper.selectByExample(mtExcelDataExample);
        if (CollectionUtils.isEmpty(mtExcelData)) {
            return null;
        }
        return mtExcelData.get(0);
    }
}
