package com.rxzh.data.manage.mapper;

import com.rxzh.data.persist.dao.rx.data.mapper.CommonMapper;
import org.junit.jupiter.api.Test;
import org.mybatis.spring.boot.test.autoconfigure.MybatisTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;

@MybatisTest
@AutoConfigureTestDatabase
@Sql(scripts = {"/sql/channel_monitor_link.sql"
        ,"/sql/product_callback.sql"
        ,"/sql/report_channel_hour_conver.sql"
        ,"/sql/transform_rule.sql"
        ,"/sql/transform_type_mapping.sql"})
@Transactional
public class CommonMapperTest {

    @Autowired
    private CommonMapper commonMapper;

    @Test
    public void testQueryProductConversionByAccountAndDate() {
        commonMapper.queryProductConversionByAccountAndDate("123","2025-05-01");
    }

}