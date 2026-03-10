package com.rxzh.data.manage.http;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import javax.net.ssl.*;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.List;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2024/9/27 20:49
 */
@Slf4j
@Component
public class RestPatchHttpBase {

    private static RestTemplate restTemplate = newCustomRestTemplate();

    public static String patch(String url, HttpHeaders httpHeaders, String JsonParam) {
        log.info("RestHttpUtils patch url={},param={}", url);
        if (httpHeaders == null) {
            httpHeaders = new HttpHeaders();
        }
        httpHeaders.add("Content-Type", "application/json; charset=UTF-8");
        HttpEntity httpEntity = new HttpEntity(JsonParam, httpHeaders);
        ResponseEntity<String> result = restTemplate.exchange(url, HttpMethod.PATCH, httpEntity, String.class);
        if (result != null && result.getBody().length() > 10000) {
            log.info("RestHttpUtils patch url={},param={},result={}", url, "result too long to log out");
        } else {
            log.info("RestHttpUtils patch url={},param={},result={}", url, result);
        }
        return result.getBody();
    }

    public static RestTemplate newCustomRestTemplate() {
        return newCustomRestTemplate(30000);
    }

    public static RestTemplate newCustomRestTemplate(int timeout) {
        SslClientHttpRequestFactory factory = new SslClientHttpRequestFactory();
        factory.setBufferRequestBody(false);
        factory.setReadTimeout(timeout);
        factory.setConnectTimeout(timeout);
        RestTemplate restTemplate = new RestTemplate(factory);
        List<HttpMessageConverter<?>> httpMessageConverters = restTemplate.getMessageConverters();
        httpMessageConverters.stream().forEach(httpMessageConverter -> {
            if (httpMessageConverter instanceof StringHttpMessageConverter) {
                StringHttpMessageConverter messageConverter = (StringHttpMessageConverter)httpMessageConverter;
                messageConverter.setDefaultCharset(Charset.forName("UTF-8"));
            }
        });
        return restTemplate;
    }

    private static class SslClientHttpRequestFactory extends HttpComponentsClientHttpRequestFactory {

        private void prepareHttpsConnection(HttpsURLConnection connection) {
            connection.setHostnameVerifier(new SkipHostnameVerifier());
            try {
                connection.setSSLSocketFactory(createSslSocketFactory());
            } catch (Exception ex) {
                // Ignore
            }
        }

        private SSLSocketFactory createSslSocketFactory() throws Exception {
            SSLContext context = SSLContext.getInstance("TLS");
            context.init(null, new TrustManager[] {new SkipX509TrustManager()}, new SecureRandom());
            return context.getSocketFactory();
        }

        private class SkipHostnameVerifier implements HostnameVerifier {

            @Override
            public boolean verify(String s, SSLSession sslSession) {
                return true;
            }
        }

        private class SkipX509TrustManager implements X509TrustManager {

            @Override
            public X509Certificate[] getAcceptedIssuers() {
                return new X509Certificate[0];
            }

            @Override
            public void checkClientTrusted(X509Certificate[] chain, String authType) {}

            @Override
            public void checkServerTrusted(X509Certificate[] chain, String authType) {}
        }
    }
}
