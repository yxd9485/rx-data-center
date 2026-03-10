package com.rxzh.data.manage.service.impl;

import com.rxzh.data.dto.oppo.req.OppoAdDataBaseReq;
import com.rxzh.data.dto.oppo.req.OppoApiMetaInfo;
import com.rxzh.data.dto.oppo.resp.OppoAdDataQueryItem;
import com.rxzh.data.dto.oppo.resp.OppoReportPageResp;
import com.rxzh.data.manage.config.NacosConfigConfiguration;
import com.rxzh.data.manage.util.oppo.OppoUtil;
import com.rxzh.data.persist.dao.rx.data.mapper.ext.OppoAdReportDayExtMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OppoServiceImplTest {

    @Mock
    private NacosConfigConfiguration nacosConfigConfiguration;

    @Mock
    private OppoAdReportDayExtMapper oppoAdReportDayExtMapper;

    @InjectMocks
    private OppoServiceImpl oppoService;

    private OppoApiMetaInfo oppoApiMetaInfo;
    private String mockDomain = "http://mock-domain.com";
    private String mockPath = "/mock-path";

    @BeforeEach
    void setUp() {
        oppoApiMetaInfo = new OppoApiMetaInfo("123","123","123");
        when(nacosConfigConfiguration.getOppoDomain()).thenReturn(mockDomain);
        when(nacosConfigConfiguration.getOppoQueryAdDataPath()).thenReturn(mockPath);
    }

    /**
     * 测试广告数据查询方法的分页处理逻辑
     * @throws Exception
     */
    @Test
    void queryAdData_ShouldHandlePagination() throws Exception {
        // 准备测试数据
        LocalDate beginDate = LocalDate.of(2025, 6, 1);
        LocalDate endDate = LocalDate.of(2025, 6, 10);

        // 模拟第一页响应数据
        // 总数据量设置为150条，每页100条，因此会产生2页数据
        OppoReportPageResp<OppoAdDataQueryItem> firstPageResp = new OppoReportPageResp<>();
        firstPageResp.setTotalCount(150);  // 设置总数据量
        List<OppoAdDataQueryItem> firstPageItems = createMockItems(100);  // 第一页100条数据
        firstPageResp.setItems(firstPageItems);

        // 模拟第二页响应数据
        OppoReportPageResp<OppoAdDataQueryItem> secondPageResp = new OppoReportPageResp<>();
        List<OppoAdDataQueryItem> secondPageItems = createMockItems(50);  // 第二页50条数据
        secondPageResp.setItems(secondPageItems);
        secondPageResp.setTotalCount(150);  // 保持总数据量一致

        try (MockedStatic<OppoUtil> mockedStatic = mockStatic(OppoUtil.class)) {
            // 模拟静态方法的行为：连续两次调用返回不同的响应
            mockedStatic.when(() -> OppoUtil.doReportPostJson(
                    eq(mockDomain + mockPath),
                    eq(OppoAdDataQueryItem.class),
                    any(OppoAdDataBaseReq.class),
                    eq(oppoApiMetaInfo)))
                    .thenReturn(firstPageResp)   // 第一次调用返回第一页数据
                    .thenReturn(secondPageResp);  // 第二次调用返回第二页数据

            // 执行被测试方法
            ReflectionTestUtils.invokeMethod(oppoService, "queryAdData",
                    beginDate, endDate, oppoApiMetaInfo);

            // 验证步骤1：使用ArgumentCaptor捕获所有请求参数
            ArgumentCaptor<OppoAdDataBaseReq> reqCaptor = ArgumentCaptor.forClass(OppoAdDataBaseReq.class);

            // 验证静态方法调用次数并捕获参数
            mockedStatic.verify(times(2), () ->
                OppoUtil.doReportPostJson(
                    eq(mockDomain + mockPath),
                    eq(OppoAdDataQueryItem.class),
                    reqCaptor.capture(),
                    eq(oppoApiMetaInfo)));

            // 验证步骤2：确认数据保存方法被调用了两次（每页数据都需要保存）
            verify(oppoAdReportDayExtMapper, times(2)).batchInsertOrUpdate(anyList());

            // 验证步骤3：确认分页参数正确性
            List<OppoAdDataBaseReq> capturedRequests = reqCaptor.getAllValues();
            // 验证捕获到两次请求
            assert capturedRequests.size() == 2 : "应该捕获到两次请求";
            // 验证页码参数正确性
            assert capturedRequests.get(0).getPage() == 1 : "第一次请求应该是第1页";
            assert capturedRequests.get(1).getPage() == 2 : "第二次请求应该是第2页";
        }
    }

    /**
     * 创建指定数量的模拟广告数据项
     * @param count 需要创建的数据项数量
     * @return 模拟的广告数据项列表
     */
    private List<OppoAdDataQueryItem> createMockItems(int count) {
        List<OppoAdDataQueryItem> items = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            items.add(new OppoAdDataQueryItem());
        }
        return items;
    }
}
