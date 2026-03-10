package com.rxzh.data.manage.mapper;

import com.rxzh.data.persist.dao.rx.data.mapper.JdTakeoutSmsMapper;
import com.rxzh.data.persist.dao.rx.data.model.JdTakeoutSms;
import org.junit.jupiter.api.Test;
import org.mybatis.spring.boot.test.autoconfigure.MybatisTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;

@MybatisTest
@AutoConfigureTestDatabase
@Sql(scripts = "/sql/jd_takeout_sms.sql")
@Transactional
class JdTakeoutSmsMapperTest {

    /**
     * 测试类描述：
     * JdTakeoutSmsMapperTest 测试了 JdTakeoutSmsMapper 接口中的 insertSelective 方法，
     * 该方法旨在对 JdTakeoutSms 的部分字段进行插入操作。
     */

    @Autowired
    private JdTakeoutSmsMapper jdTakeoutSmsMapper;

    @Test
    void testInsertSelective_Success() {
        // 模拟一个部分字段的 JdTakeoutSms 对象
        JdTakeoutSms sms = new JdTakeoutSms();
        sms.setAdid("TestAdid");
        sms.setRestaurantName("TestRestaurant");

        // 使用 Mockito 模拟接口行为

        // 执行方法并验证输出
        int result = jdTakeoutSmsMapper.insertSelective(sms);
        assertEquals(1, result);
    }
}