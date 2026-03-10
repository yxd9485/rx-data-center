package com.rxzh.data.manage.util.converter;

import com.rxzh.data.persist.dao.rx.data.model.AmountInfo;
import com.rxzh.data.persist.dao.rx.data.model.AmountTransformConversion;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * 测试类：AmountInfoConverterTest
 * 测试方法：infoToTransformConversion
 * 说明：验证 AmountInfoConverter 类中的 infoToTransformConversion 方法的正确性。
 */
class AmountInfoConverterTest {

    @Test
    void testInfoToTransformConversionWithFullData() {
        // 初始化测试数据
        AmountInfo amountInfo = new AmountInfo();
        amountInfo.setId(1);
        amountInfo.setStartTime(LocalDateTime.of(2023, 5, 28, 10, 30));
        amountInfo.setAdvertiserName("TestAdvertiser");
        amountInfo.setAdvertiserJob("TestJob");
        amountInfo.setCanlPip("PIPValue");
        amountInfo.setAgentName("AgentName");
        amountInfo.setAccountName("AccountName");
        amountInfo.setAdid("AdId1");
        amountInfo.setCreateTime(LocalDateTime.of(2023, 5, 27, 15, 20));
        amountInfo.setUpdateTime(LocalDateTime.of(2023, 5, 28, 15, 20));

        // 调用被测试方法
        AmountTransformConversion result = AmountInfoConverter.INSTANCE.infoToTransformConversion(amountInfo);

        // 验证结果
        assertNull(result.getId());
        assertEquals(amountInfo.getId(), result.getAmountId());
        assertEquals(amountInfo.getStartTime(), result.getStartTime());
        assertEquals(amountInfo.getAdvertiserName(), result.getAdvertiserName());
        assertEquals(amountInfo.getAdvertiserJob(), result.getAdvertiserJob());
        assertEquals(amountInfo.getCanlPip(), result.getCanlPip());
        assertEquals(amountInfo.getAgentName(), result.getAgentName());
        assertEquals(amountInfo.getAccountName(), result.getAccountName());
        assertEquals(amountInfo.getAdid(), result.getAdid());
        assertEquals(amountInfo.getCreateTime(), result.getCreateTime());
        assertEquals(amountInfo.getUpdateTime(), result.getUpdateTime());
    }

    @Test
    void testInfoToTransformConversionWithNullValues() {
        // 初始化测试数据
        AmountInfo amountInfo = new AmountInfo();
        amountInfo.setId(null);
        amountInfo.setStartTime(null);

        // 调用被测试方法
        AmountTransformConversion result = AmountInfoConverter.INSTANCE.infoToTransformConversion(amountInfo);

        // 验证结果
        assertNull(result.getId());
        assertNull(result.getAmountId());
        assertNull(result.getStartTime());
        assertNull(result.getAdvertiserName());
        assertNull(result.getAdvertiserJob());
        assertNull(result.getCanlPip());
        assertNull(result.getAgentName());
        assertNull(result.getAccountName());
        assertNull(result.getAdid());
        assertNull(result.getCreateTime());
        assertNull(result.getUpdateTime());
    }

    @Test
    void testInfoToTransformConversionWithPartialData() {
        // 初始化测试数据
        AmountInfo amountInfo = new AmountInfo();
        amountInfo.setId(2);
        amountInfo.setAdvertiserName("PartialAdvertiser");
        amountInfo.setAccountName("PartialAccount");

        // 调用被测试方法
        AmountTransformConversion result = AmountInfoConverter.INSTANCE.infoToTransformConversion(amountInfo);

        // 验证结果
        assertNull(result.getId());
        assertEquals(amountInfo.getId(), result.getAmountId());
        assertNull(result.getStartTime());
        assertEquals(amountInfo.getAdvertiserName(), result.getAdvertiserName());
        assertNull(result.getAdvertiserJob());
        assertNull(result.getCanlPip());
        assertNull(result.getAgentName());
        assertEquals(amountInfo.getAccountName(), result.getAccountName());
        assertNull(result.getAdid());
        assertNull(result.getCreateTime());
        assertNull(result.getUpdateTime());
    }
}