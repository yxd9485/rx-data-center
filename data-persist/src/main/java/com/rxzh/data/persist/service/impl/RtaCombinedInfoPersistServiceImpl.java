package com.rxzh.data.persist.service.impl;

import com.rxzh.data.persist.dao.rx.data.mapper.RtaCombinedInfoMapper;
import com.rxzh.data.persist.dao.rx.data.model.RtaCombinedInfoExample;
import com.rxzh.data.persist.dao.rx.data.model.RtaCombinedInfoWithBLOBs;
import com.rxzh.data.persist.service.RtaCombinedInfoPersistService;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/1/23 17:06
 */
@Service("rtaCombinedInfoPersistService")
public class RtaCombinedInfoPersistServiceImpl implements RtaCombinedInfoPersistService {

    @Resource
    private RtaCombinedInfoMapper rtaCombinedInfoMapper;

    @Override
    public RtaCombinedInfoWithBLOBs queryReqId(String reqId) {
        RtaCombinedInfoExample example = new RtaCombinedInfoExample();
        RtaCombinedInfoExample.Criteria criteria = example.createCriteria();
        criteria.andReqIdEqualTo(reqId);
        List<RtaCombinedInfoWithBLOBs> rtaCombinedInfoWithBLOBs =
            rtaCombinedInfoMapper.selectByExampleWithBLOBs(example);
        if (CollectionUtils.isEmpty(rtaCombinedInfoWithBLOBs)) {
            return null;
        }
        return rtaCombinedInfoWithBLOBs.get(0);
    }

    @Override
    public int insertSelective(RtaCombinedInfoWithBLOBs record) {
        return rtaCombinedInfoMapper.insertSelective(record);
    }
}
