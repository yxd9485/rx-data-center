package com.rxzh.data.manage.service.impl;

import com.rxzh.data.dto.vivo.v2.PageResponse;
import com.rxzh.data.dto.vivo.v2.VivoApiResponse;
import com.rxzh.data.dto.vivo.v2.resp.AccountAdvertiserResp;
import com.rxzh.data.dto.vivo.v2.resp.AccountAgentFetchResp;
import com.rxzh.data.dto.vivo.v2.resp.Oauth2TokenResp;
import com.rxzh.data.manage.config.NacosConfigConfiguration;
import com.rxzh.data.manage.exception.vivo.VivoApiException;
import com.rxzh.data.manage.http.HttpInvoke;
import com.rxzh.data.persist.service.ThirdTokenConfigPersistService;
import com.rxzh.data.persist.service.VivoAccountInfoPersistService;
import com.rxzh.data.utils.JsonUtils;
import org.apache.commons.lang3.reflect.FieldUtils;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.util.ReflectionUtils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

public class VivoServiceImplTest {


    public static final String accountAdvertiserQueryjson = "{\n" +
            "    \"code\": 0,\n" +
            "    \"message\": \"请求成功\",\n" +
            "    \"data\": {\n" +
            "        \"pageInfo\": {\n" +
            "            \"pageCount\": 3,\n" +
            "            \"pageIndex\": 2,\n" +
            "            \"pageSize\": 5,\n" +
            "            \"rowCount\": 12\n" +
            "        },\n" +
            "        \"list\": [\n" +
            "            {\n" +
            "                \"name\": \"qiqiqi\",\n" +
            "                \"uuid\": \"76c85f0888fc1bfb6078\",\n" +
            "                \"status\": 2\n" +
            "            },\n" +
            "            {\n" +
            "                \"name\": \"tititi\",\n" +
            "                \"uuid\": \"5bbe504c6ee8bcb614e1\",\n" +
            "                \"status\": 2\n" +
            "            },\n" +
            "            {\n" +
            "                \"name\": \"titititi\",\n" +
            "                \"uuid\": \"590e151d241372c146cc\",\n" +
            "                \"status\": 2\n" +
            "            },\n" +
            "            {\n" +
            "                \"name\": \"lqqqqq\",\n" +
            "                \"uuid\": \"ceb788012cd437e7c3f3\",\n" +
            "                \"status\": 2\n" +
            "            },\n" +
            "            {\n" +
            "                \"name\": \"yiyiyi\",\n" +
            "                \"uuid\": \"94c4e8ac4cd6d0416acc\",\n" +
            "                \"status\": 2\n" +
            "            }\n" +
            "        ]\n" +
            "    }\n" +
            "}";

    /**
     * 测试方法：验证vivoService的v2QueryOauthToken方法在成功场景下的行为。
     *
     * 功能描述：
     * 该测试方法主要验证v2QueryOauthToken在提供正确的授权码和状态时是否能够正确处理OAuth令牌获取流程。主要包括：
     * 1. 模拟外部依赖如HTTP接口调用、配置信息等。
     * 2. 验证方法包含的数据库操作是否按预期行为触发。
     * 3. 验证线程池相关的逻辑以及请求响应的处理是否正确。
     *
     * 测试步骤：
     * 1. 准备模拟的测试数据，包括授权码、状态以及返回的OAuth令牌等。
     * 2. 模拟依赖项，如HttpInvoke、配置服务和持久化接口。
     * 3. 调用v2QueryOauthToken方法执行测试。
     * 4. 验证模拟对象的方法调用次数以保证内部逻辑正确执行。
     * 5. 验证线程池中是否完成了相应的任务提交和关闭操作。
     *
     * 测试依赖：
     * - 使用Mockito进行依赖模拟，例如配置服务和HTTP接口调用工具。
     * - 使用反射工具将模拟对象注入被测类中的私有字段。
     *
     * 验证点：
     * - HttpInvoke的getStr方法是否被正确调用。
     * - ThirdTokenConfigPersistService和VivoAccountInfoPersistService接口是否按预期执行数据库操作。
     * - 线程池executor是否按预期执行并完成任务。
     */
    @Test
    public void testV2QueryOauthToken_SuccessCase() {
        // 准备测试数据
        String code = "testCode";
        String state = "testState";
        String mockAccessToken = "mockAccessToken";
        String mockRefreshToken = "mockRefreshToken";
        String mockTokenDate = "2026-01-01 13:00:00";
        String mockRefreshTokenDate = "2026-02-01 13:00:00";

        Oauth2TokenResp mockOauth2TokenResp = new Oauth2TokenResp();
        mockOauth2TokenResp.setAccessToken(mockAccessToken);
        mockOauth2TokenResp.setRefreshToken(mockRefreshToken);
        mockOauth2TokenResp.setTokenDate(mockTokenDate);
        mockOauth2TokenResp.setRefreshTokenDate(mockRefreshTokenDate);

        AccountAgentFetchResp mockAccountAgentFetchResp = new AccountAgentFetchResp();
        mockAccountAgentFetchResp.setUuid("mockUuid");
        mockAccountAgentFetchResp.setName("mockName");
        mockAccountAgentFetchResp.setCompanyName("mockCompanyName");

        // 模拟依赖
        HttpInvoke mockHttpInvoke = Mockito.mock(HttpInvoke.class);
        NacosConfigConfiguration mockConfig = Mockito.mock(NacosConfigConfiguration.class);
        ThirdTokenConfigPersistService mockTokenService = Mockito.mock(ThirdTokenConfigPersistService.class);
        VivoAccountInfoPersistService mockAccountService = Mockito.mock(VivoAccountInfoPersistService.class);
        VivoServiceImpl vivoService = new VivoServiceImpl();


        ReflectionUtils.setField(
                FieldUtils.getDeclaredField(VivoServiceImpl.class, "nacosConfigConfiguration", true)
                , vivoService, mockConfig);
        ReflectionUtils.setField(
                FieldUtils.getDeclaredField(VivoServiceImpl.class, "httpInvoke", true)
                , vivoService, mockHttpInvoke);
        ReflectionUtils.setField(
                FieldUtils.getDeclaredField(VivoServiceImpl.class, "vivoAccountInfoPersistService", true)
                , vivoService, mockAccountService);
        ReflectionUtils.setField(
                FieldUtils.getDeclaredField(VivoServiceImpl.class, "thirdTokenConfigPersistService", true)
                , vivoService, mockTokenService);

        when(mockConfig.getVivoAuthTokenUrl()).thenReturn("http://mockAuthTokenUrl");
        when(mockConfig.getAccountAgentFetchUrl()).thenReturn("http://mockAccountAgentFetchUrl");
        when(mockConfig.getAccountAdvertiserUrl()).thenReturn("http://mockAccountAdvertiserUrl");
        when(mockHttpInvoke.getStr(any(String.class), any(), any())).thenAnswer(invocation -> {
            String url = invocation.getArgument(0, String.class);
            VivoApiResponse resp = new VivoApiResponse<>();
            resp.setCode(0);
            if (url.contains("mockAuthTokenUrl")) {
                resp.setData(mockOauth2TokenResp);
                return JsonUtils.toJson(resp);
            } else if (url.contains("mockAccountAgentFetchUrl")) {
                String json = "{\n" +
                        "\t\"code\": 0,\n" +
                        "\t\"message\": \"请求成功\",\n" +
                        "\t\"data\": {\n" +
                        "       \"registerSource\": 4,\n" +
                        "        \"level\": 2,\n" +
                        "        \"companyName\": \"xxxx有限公司\",\n" +
                        "        \"name\": \"xxxx\",\n" +
                        "        \"uuid\": \"xxxxxxxxxxxxxxxxxx\",\n" +
                        "        \"status\": 2\n" +
                        "\t}\n" +
                        "}";
                return json;
            }
            return null;
        });

        when(mockHttpInvoke.postJson(any(String.class), any(), any())).thenAnswer(invocation -> {
            String url = invocation.getArgument(0, String.class);
            VivoApiResponse resp = new VivoApiResponse<>();
            resp.setCode(0);
            if (url.contains("mockAccountAdvertiserUrl")) {
                return accountAdvertiserQueryjson;
            }
            return null;
        });

        when(mockTokenService.selectByAccount(eq("VIVO"), any())).thenReturn(null);

        // 执行测试
        vivoService.v2QueryOauthToken(code, state, "111");

        // 验证操作
        Mockito.verify(mockHttpInvoke, Mockito.times(2)).getStr(any(), any(), any());
        Mockito.verify(mockTokenService, Mockito.times(1)).insertSelective(any());

        ThreadPoolTaskExecutor executor = (ThreadPoolTaskExecutor)ReflectionUtils.getField(
                FieldUtils.getDeclaredField(VivoServiceImpl.class, "authExecutor", true)
                , vivoService);
        executor.shutdown();
        Mockito.verify(mockTokenService, Mockito.times(1)).selectByAccount(any(),any());
        Mockito.verify(mockAccountService, Mockito.times(15)).insertSelective(any());
    }

    /**
     * 测试方法：验证vivoService的v2QueryOauthToken方法在失败场景下的行为。
     *
     * 功能描述：
     * 本测试方法用于验证在vivoService的v2QueryOauthToken方法中，当第三方接口返回失败响应时，程序是否正确抛出异常。
     *
     * 测试详情：
     * 1. 模拟外部依赖：
     *    - HTTP调用工具HttpInvoke模拟第三方接口调用。
     *    - 配置服务NacosConfigConfiguration模拟获取第三方接口的URL。
     * 2. 通过Mockito配置模拟依赖的行为：
     *    - 设置第三方接口的特定URL返回值。
     *    - 模拟HttpInvoke的getStr方法返回失败的API响应数据。
     * 3. 通过反射工具将上述模拟依赖注入到目标测试类的私有字段中。
     * 4. 调用v2QueryOauthToken方法，并验证抛出的异常是否为VivoApiException。
     * 5. 验证HttpInvoke的getStr方法是否被正确调用一次。
     *
     * 预期结果：
     * 1. 当接口返回失败响应时，v2QueryOauthToken方法应抛出VivoApiException。
     * 2. HttpInvoke的getStr方法被正确调用一次。
     */
    @Test
    public void testV2QueryOauthToken_FailureCase() {
        // 准备测试数据
        String code = "testCode";
        String state = "testState";

        // 模拟依赖
        HttpInvoke mockHttpInvoke = Mockito.mock(HttpInvoke.class);
        NacosConfigConfiguration mockConfig = Mockito.mock(NacosConfigConfiguration.class);
        VivoServiceImpl vivoService = new VivoServiceImpl();

        ReflectionUtils.setField(
                FieldUtils.getDeclaredField(VivoServiceImpl.class, "nacosConfigConfiguration", true)
                , vivoService, mockConfig);
        ReflectionUtils.setField(
                FieldUtils.getDeclaredField(VivoServiceImpl.class, "httpInvoke", true)
                , vivoService, mockHttpInvoke);

        when(mockConfig.getVivoAuthTokenUrl()).thenReturn("http://mockAuthTokenUrl");
        when(mockHttpInvoke.getStr(any(String.class), any(), any())).thenReturn("{\"message\":false, \"code\":500}");

        // 执行测试并断言异常
        assertThrows(VivoApiException.class, () -> vivoService.v2QueryOauthToken(code, state, "111"));

        // 验证操作
        Mockito.verify(mockHttpInvoke, Mockito.times(1)).getStr(any(), any(), any());
    }

    /**
     * 测试方法：验证VivoServiceImpl类中doPostPageApi方法的行为。
     *
     * 功能描述：
     * 本测试方法主要用于校验doPostPageApi方法在接收分页请求URL、目标类型以及参数时，是否能够正确发起HTTP POST请求，
     * 并处理返回结果以生成分页响应对象。
     *
     * 测试详情：
     * 1. 模拟依赖行为：
     *    - 使用Mockito创建HttpInvoke接口的模拟对象，并为其方法postJson设置特定行为。
     *    - 使用ReflectionUtils工具将模拟对象注入到VivoServiceImpl类的httpInvoke字段中。
     * 2. 设置模拟行为：
     *    - 配置postJson方法，根据请求URL匹配返回相应的模拟JSON数据内容。
     * 3. 执行测试逻辑：
     *    - 调用doPostPageApi方法，传递模拟的URL、目标类型AccountAdvertiserResp，以及空参数。
     *    - 校验返回的PageResponse对象是否包含预期的分页信息。
     * 4. 验证点：
     *    - 验证返回结果中的分页页数是否正确。
     *    - 验证返回结果中的数据列表大小是否符合预期。
     *
     * 测试依赖：
     * - 使用Mockito创建HttpInvoke模拟对象。
     * - 使用Reflection工具注入私有字段作为依赖。
     * - 提供固定的模拟URL和分页的JSON返回内容。
     */
    @Test
    public void testDoPostPageApi(){
        // 模拟依赖
        HttpInvoke mockHttpInvoke = Mockito.mock(HttpInvoke.class);
        VivoServiceImpl vivoService = new VivoServiceImpl();

        ReflectionUtils.setField(
                FieldUtils.getDeclaredField(VivoServiceImpl.class, "httpInvoke", true)
                , vivoService, mockHttpInvoke);
        String mockUrl = "https://aaa.com";
        when(mockHttpInvoke.postJson(any(String.class), any(), any())).thenAnswer(invocation -> {
            String url = invocation.getArgument(0, String.class);
            VivoApiResponse resp = new VivoApiResponse<>();
            resp.setCode(0);
            if (url.startsWith(mockUrl)) {
                return accountAdvertiserQueryjson;
            }
            return null;
        });


        PageResponse<AccountAdvertiserResp> accountAdvertiserRespPageResponse = vivoService.doPostPageApi(mockUrl, AccountAdvertiserResp.class, null);
        assertEquals(3, accountAdvertiserRespPageResponse.getPageInfo().getPageCount());
        assertEquals(5, accountAdvertiserRespPageResponse.getList().size());

    }
}