package com.rxzh.data.manage.service.jdtu;

import com.rxzh.data.dto.base.BaseResponse;
import com.rxzh.data.manage.entity.vo.req.JdTakeoutReq;
import com.rxzh.data.persist.dao.rx.data.model.JdTakeout;

public interface JdTakeoutService {
    /**
     * 插入或更新记录
     *
     * @param entity 实体对象
     * @return 操作结果
     */
    boolean saveOrUpdateByContact(JdTakeout entity);


    /**
     * 发送短信功能。
     *
     * @param contactInfo 联系信息，用于指定短信接收者。
     * @return 包含操作结果的响应对象，若成功发送返回状态为成功，若失败包含错误信息。
     */
    BaseResponse<Void> sendSms(JdTakeoutReq contactInfo);

    /**
     * 检查验证码
     * @param contactInfo 联系信息，短信接收者。
     * @param captcha 验证码。
     * @return
     */
    boolean checkSms(String contactInfo, String captcha);

}