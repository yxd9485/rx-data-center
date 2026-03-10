package com.rxzh.data.manage.mapper;

import cn.hutool.core.util.IdUtil;
import com.rxzh.data.persist.dao.rx.data.enums.jdtu.JdTuContactTypeEnum;
import com.rxzh.data.persist.dao.rx.data.mapper.AmountInfoMapper;
import com.rxzh.data.persist.dao.rx.data.mapper.JdTakeoutMapper;
import com.rxzh.data.persist.dao.rx.data.model.AmountInfo;
import com.rxzh.data.persist.dao.rx.data.model.JdTakeout;
import org.junit.jupiter.api.Test;
import org.mybatis.spring.boot.test.autoconfigure.MybatisTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@MybatisTest
@AutoConfigureTestDatabase
@Sql(scripts = "/sql/amount_info.sql")
@Transactional
public class AmountInfoMapperTest {

    @Autowired
    private AmountInfoMapper amountInfoMapper;

    @Test
    public void testInsertSelective() {
        AmountInfo amountInfo = new AmountInfo();
        amountInfo.setAccountName("Test Account Selective");
        amountInfo.setAdvertiserName("Test Advertiser Selective");

        int result = amountInfoMapper.insertSelective(amountInfo);
        assertThat(result).isEqualTo(1);
        assertNotNull(amountInfo.getId());

        AmountInfo retrieved = amountInfoMapper.selectByPrimaryKey(amountInfo.getId());
        assertNotNull(retrieved);
        assertThat(retrieved.getAccountName()).isEqualTo(amountInfo.getAccountName());
        assertThat(retrieved.getAdvertiserName()).isEqualTo(amountInfo.getAdvertiserName());
    }

}