package com.rxzh.data.api.qutoutiao;

import com.rxzh.data.dto.qutoutiao.AudienceRes;
import com.rxzh.data.dto.qutoutiao.QttCosRes;

/**
 * description: 描述<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2025/2/11 14:26
 */
public interface QutoutiaoDataService {

    void queryReport(String type);

    /**
     * 查询账户信息
     * @return
     */
    void queryAccountInfo();


    /**
     * 刷新token
     */
    void queryToken();

    /**
     * 广告账户信息
     * @return
     */
    void queryAccount();


    /**
     * 获取COS权限
     * @return
     */
    QttCosRes queryCos();

    /**
     * 查询STS临时授权人群包上传
     * @return
     */
    AudienceRes querySts();












}
