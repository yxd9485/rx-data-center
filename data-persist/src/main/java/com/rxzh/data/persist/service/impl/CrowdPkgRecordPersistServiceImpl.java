package com.rxzh.data.persist.service.impl;

import com.rxzh.data.persist.dao.rx.data.mapper.CrowdPkgRecordMapper;
import com.rxzh.data.persist.dao.rx.data.model.CrowdPkgRecord;
import com.rxzh.data.persist.dao.rx.data.model.CrowdPkgRecordExample;
import com.rxzh.data.persist.service.CrowdPkgRecordPersistService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/6/10 15:06
 */
@Service("crowdPkgRecordPersistService")
public class CrowdPkgRecordPersistServiceImpl implements CrowdPkgRecordPersistService {

    @Resource
    private CrowdPkgRecordMapper crowdPkgRecordMapper;


    @Override
    public List<CrowdPkgRecord> queryCrowdPackName(String crowdPackName) {
        CrowdPkgRecordExample crowdPkgRecordExample = new CrowdPkgRecordExample();
        CrowdPkgRecordExample.Criteria criteria = crowdPkgRecordExample.createCriteria();
        criteria.andCrowdPackNameEqualTo(crowdPackName);
        return crowdPkgRecordMapper.selectByExample(crowdPkgRecordExample);
    }

    @Override
    public int updateByPrimaryKeySelective(CrowdPkgRecord crowdPkgRecord) {
        return crowdPkgRecordMapper.updateByPrimaryKeySelective(crowdPkgRecord);
    }
}
