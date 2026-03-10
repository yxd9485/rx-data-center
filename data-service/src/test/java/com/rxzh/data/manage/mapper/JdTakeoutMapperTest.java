package com.rxzh.data.manage.mapper;

import cn.hutool.core.util.IdUtil;
import com.rxzh.data.persist.dao.rx.data.enums.jdtu.JdTuContactTypeEnum;
import com.rxzh.data.persist.dao.rx.data.mapper.JdTakeoutMapper;
import com.rxzh.data.persist.dao.rx.data.model.JdTakeout;
import org.junit.jupiter.api.Test;
import org.mybatis.spring.boot.test.autoconfigure.MybatisTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@MybatisTest
@AutoConfigureTestDatabase
@Sql(scripts = "/sql/jd_takeout.sql")
@Transactional
public class JdTakeoutMapperTest {

    @Autowired
    private JdTakeoutMapper jdTakeoutMapper;

    @Test
    public void testInsert() {
        JdTakeout entity = new JdTakeout();
        long snowflakeNextId = IdUtil.getSnowflakeNextId();
        entity.setId(snowflakeNextId);
        entity.setClickTime(LocalDateTime.now());
        entity.setRegisterTime(LocalDateTime.now());
        entity.setFormVersion("1.0");
        entity.setAdid("AD123");
        entity.setRestaurantName("Test Restaurant");
        entity.setContactName("John Doe");
        entity.setContactInfo("123456789");
        entity.setContactType(JdTuContactTypeEnum.PHONE.getCode());
        entity.seteWechat("asd21");
        entity.setCaptcha("1234");
        entity.setNote("Test Note");
        entity.setAssignStatus("PENDING");
        jdTakeoutMapper.insertSelective(entity);

        JdTakeout retrieved = jdTakeoutMapper.selectByPrimaryKey(snowflakeNextId);

        assertThat(retrieved)
                .isNotNull()
                .usingRecursiveComparison()
                .ignoringFields("clickTime","registerTime","createTime", "updateTime")
                .isEqualTo(entity);


        // 时间字段采用模糊比较
        assertThat(entity.getClickTime())
                .isCloseTo(retrieved.getClickTime(), within(50, ChronoUnit.MILLIS));

        assertThat(entity.getRegisterTime())
                .isCloseTo(retrieved.getRegisterTime(), within(50, ChronoUnit.MILLIS));

        assertNotNull(retrieved.getCreateTime());
        assertNotNull(retrieved.getUpdateTime());
    }

}