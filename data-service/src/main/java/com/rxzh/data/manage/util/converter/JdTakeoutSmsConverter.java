package com.rxzh.data.manage.util.converter;

import com.rxzh.data.manage.entity.vo.req.JdTakeoutReq;
import com.rxzh.data.persist.dao.rx.data.model.JdTakeoutSms;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

@Mapper
public interface JdTakeoutSmsConverter {

    JdTakeoutSmsConverter INSTANCE = Mappers.getMapper( JdTakeoutSmsConverter.class );


    JdTakeoutSms voToPo(JdTakeoutReq req);

    // 转换为北京时间
    default LocalDateTime zonedDateTimeToLocalDateTime(ZonedDateTime dateTime) {
        if (dateTime == null) {
            return null;
        }
        // 先转换到北京时区，再获取本地时间
        ZoneId beijingZone = ZoneId.of("Asia/Shanghai");
        return dateTime.withZoneSameInstant(beijingZone).toLocalDateTime();
    }


}
