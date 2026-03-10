package com.rxzh.data.manage.util.sms.aliyun;

import com.aliyun.auth.credentials.Credential;
import com.aliyun.auth.credentials.provider.StaticCredentialProvider;
import com.aliyun.sdk.service.dysmsapi20170525.AsyncClient;
import com.aliyun.sdk.service.dysmsapi20170525.models.*;
import com.rxzh.data.manage.config.AliYunSdkProp;
import darabonba.core.client.ClientOverrideConfiguration;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

/**
 * 阿里云短信提供商的实现类，负责使用阿里云短信服务发送短信。
 * 所有短信发送配置均来自 {@link AliYunSdkProp}。
 * <br/>
 * <a href='https://next.api.aliyun.com/api/Dysmsapi/2017-05-25/SendSms?params={%22RegionId%22:%22cn-hangzhou%22,%22PhoneNumbers%22:%22%22,%22SignName%22:%22%22,%22TemplateCode%22:%22%E6%B5%8B%E8%AF%95%E4%B8%93%E7%94%A8%22}&RegionId=cn-qingdao&tab=DEMO'>
 *     sdk示例</a>
 *
 */
@Slf4j
@Component
public class AliYunSmsProvider implements DisposableBean {

    private final AliYunSdkProp config;

    private final AsyncClient client;

    public AliYunSmsProvider(@Autowired AliYunSdkProp config) {
        this.config = config;
        this.client = initClient();
    }

    /**
     * 初始化并获取阿里云短信服务的异步客户端。
     * 该方法会通过配置信息构造客户端，包括区域、凭证、以及相关配置。
     *
     * @return 已配置好的 {@link AsyncClient} 实例，用于异步调用阿里云短信服务接口。
     */
    private AsyncClient initClient() {
        // HttpClient 配置
        /*HttpClient httpClient = new ApacheAsyncHttpClientBuilder()
                .connectionTimeout(Duration.ofSeconds(10)) // 设置连接超时时间，默认10秒
                .responseTimeout(Duration.ofSeconds(10)) // 设置响应超时时间，默认20秒
                .maxConnections(128) // 设置连接池大小
                .maxIdleTimeOut(Duration.ofSeconds(50)) // 设置连接池超时时间，默认30秒
                // 配置代理
                .proxy(new ProxyOptions(ProxyOptions.Type.HTTP, new InetSocketAddress("<your-proxy-hostname>", 9001))
                        .setCredentials("<your-proxy-username>", "<your-proxy-password>"))
                // 如果是https连接，需要配置证书，或者忽略证书(.ignoreSSL(true))
                .x509TrustManagers(new X509TrustManager[]{})
                .keyManagers(new KeyManager[]{})
                .ignoreSSL(false)
                .build();*/

        // 配置凭证认证信息，包括ak、secret、token
        StaticCredentialProvider provider = StaticCredentialProvider.create(Credential.builder()
                // 请确保环境变量ALIBABA_CLOUD_ACCESS_KEY_ID和ALIBABA_CLOUD_ACCESS_KEY_SECRET已设置
//                .accessKeyId(System.getenv("ALIBABA_CLOUD_ACCESS_KEY_ID"))
//                .accessKeySecret(System.getenv("ALIBABA_CLOUD_ACCESS_KEY_SECRET"))
                .accessKeyId(config.getAccessKeyId())
                .accessKeySecret(config.getAccessKeySecret())
                //.securityToken(System.getenv("ALIBABA_CLOUD_SECURITY_TOKEN")) // 使用STS token
                .build());

        // 配置客户端
        return AsyncClient.builder()
                .region(config.getRegion()) // 区域ID
                //.httpClient(httpClient) // 使用配置的HttpClient，否则使用默认的HttpClient(Apache HttpClient)
                .credentialsProvider(provider)
                //.serviceConfiguration(Configuration.create()) // 服务级别配置
                // 客户端级别配置重写，可以设置Endpoint、Http请求参数等
                .overrideConfiguration(
                        ClientOverrideConfiguration.create()
                                // Endpoint参考 https://api.aliyun.com/product/Dysmsapi
                                .setEndpointOverride(config.getEndpoint())
                        //.setConnectTimeout(Duration.ofSeconds(30))
                )
        .build();

    }

    @Override
    public void destroy() throws Exception {
        this.client.close();
    }

    /**
     * 使用阿里云短信服务发送短信的同步方法。
     *
     * @param phoneNumber 接收短信的手机号码。
     * @param signName 短信签名名称。
     * @param templateCode 短信模板代码。
     * @param templateParams 短信模板参数，内容格式必须满足模板的参数要求。
     * @return 包含短信发送结果的 {@link SendSmsResponse} 对象。
     * @throws ExecutionException 在异步任务的执行过程中发生异常时抛出。
     * @throws InterruptedException 如果线程在等待异步任务完成时被中断。
     */
    public SendSmsResponse sendSms(String phoneNumber, String signName, String templateCode, String templateParams) throws ExecutionException, InterruptedException {
        CompletableFuture<SendSmsResponse> response = doSend(phoneNumber, signName, templateCode, templateParams);
        // 同步获取API请求的返回值
        return response.get();
    }

    /**
     * 异步发送短信的方法。
     *
     * @param phoneNumber 接收短信的手机号码。
     * @param signName 短信签名名称。
     * @param templateCode 短信模板代码。
     * @param templateParams 短信模板参数，内容格式必须满足模板的参数要求。
     * @return 一个 {@link CompletableFuture} 对象，表示异步发送短信请求的执行结果，
     *         其返回值为 {@link SendSmsResponse}，包含短信服务的响应信息。
     */
    public CompletableFuture<SendSmsResponse> sendSmsAsync(String phoneNumber, String signName, String templateCode, String templateParams) {
        return doSend(phoneNumber, signName, templateCode, templateParams);

    }

    private CompletableFuture<SendSmsResponse> doSend(String phoneNumber, String signName, String templateCode, String templateParams) {
        log.info("使用阿里云发送短信，手机号: {}, 签名: {}, 模板: {}, 参数: {}", phoneNumber, signName, templateCode, templateParams);
        // API请求参数设置
        SendSmsRequest sendSmsRequest = SendSmsRequest.builder()
                .phoneNumbers(phoneNumber)
                .signName(signName)
                .templateCode(templateCode)
                .templateParam(templateParams)
                // 请求级别配置重写，可以设置Http请求参数等
                // .requestConfiguration(RequestConfiguration.create().setHttpHeaders(new HttpHeaders()))
                .build();
        // 异步获取API请求的返回值
        return client.sendSms(sendSmsRequest);
    }



}