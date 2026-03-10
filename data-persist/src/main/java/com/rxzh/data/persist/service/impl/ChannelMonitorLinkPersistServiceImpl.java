package com.rxzh.data.persist.service.impl;

import com.rxzh.data.persist.dao.rx.data.mapper.ChannelMonitorLinkMapper;
import com.rxzh.data.persist.dao.rx.data.model.ChannelMonitorLink;
import com.rxzh.data.persist.dao.rx.data.model.ChannelMonitorLinkExample;
import com.rxzh.data.persist.service.ChannelMonitorLinkPersistService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/5/9 17:33
 */
@Service("channelMonitorLinkPersistService")
public class ChannelMonitorLinkPersistServiceImpl implements ChannelMonitorLinkPersistService {

    @Resource
    private ChannelMonitorLinkMapper channelMonitorLinkMapper;

    @Override
    public List<ChannelMonitorLink> queryByAccountId(String accountId) {
        ChannelMonitorLinkExample channelMonitorLinkExample = new ChannelMonitorLinkExample();
        ChannelMonitorLinkExample.Criteria criteria = channelMonitorLinkExample.createCriteria();
        criteria.andAccountIdEqualTo(accountId);
        return channelMonitorLinkMapper.selectByExample(channelMonitorLinkExample);
    }
}
