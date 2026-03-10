package com.rxzh.data.manage.http;

import com.rxzh.data.utils.JsonUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.util.ObjectUtils;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import javax.net.ssl.*;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2024/9/27 20:28
 */
@Slf4j
@Component
public class RestHttpBase {

    private static RestTemplate restTemplate = newCustomRestTemplate();

    public static byte[] postProto(String url, byte[] requestBytes, HttpHeaders headers) {
        if (headers == null) {
            headers = new HttpHeaders();
        }
        // 创建 RestTemplate 实例
        // RestTemplate restTemplate = new RestTemplate();

        // 设置请求头
        headers.setContentType(MediaType.parseMediaType("application/x-protobuf"));
        // 创建 HttpEntity 对象
        HttpEntity<byte[]> entity = new HttpEntity<>(requestBytes, headers);

        byte[] responseBytes = null;
        log.info("POST [x-protobuf] 请求地址->{} [Header]->{} 请求参数->{}", url, headers, new String(requestBytes));
        try {
            // 发送 POST 请求
            ResponseEntity<byte[]> response = restTemplate.exchange(url, HttpMethod.POST, entity, byte[].class);
            // 处理响应
            if (response.getStatusCode() == HttpStatus.OK) {
                responseBytes = response.getBody();
                // 这里需要根据实际的响应 Protobuf 类进行解析
                // 例如：RtaResponse responseObj = RtaResponse.parseFrom(responseBytes);
                log.info("请求成功，响应状态码:{} 响应结果->{}", response.getStatusCode(), response.getBody());
            } else {
                log.info("请求失败，响应状态码:{} 响应结果->{}", response.getStatusCode(), response.getBody());
            }
        } catch (Exception e) {
            log.info("POST [x-protobuf] 请求地址->{} [Header]->{} 请求参数->{} 异常信息->", url, headers, new String(requestBytes),
                e);
            e.printStackTrace();
        }

        return responseBytes;

    }

    public static String get(String url, Map<String, Object> param) {
        log.info("RestHttpUtils get url={},param={}", url, param);
        String result = restTemplate.getForObject(url, String.class, param);
        log.info("RestHttpUtils get url={},param={},result={}", url, param, result);
        return result;
    }

    public static String delete(String url, HttpHeaders httpHeaders) {
        if (httpHeaders == null) {
            httpHeaders = new HttpHeaders();
        }
        // header填充
        HttpEntity<MultiValueMap<String, Object>> request = new HttpEntity(null, httpHeaders);
        log.info("RestHttpUtils delete url={}", url);
        ResponseEntity<String> result = restTemplate.exchange(url, HttpMethod.DELETE, request, String.class);
        if (!ObjectUtils.isEmpty(result.getBody()) && result.getBody().length() > 10000) {
            log.info("RestHttpUtils delete url={},result={}", url, "result too long to log out");
        } else {
            log.info("RestHttpUtils delete url={},result={}", url, result);
        }
        return result.getBody();
    }

    public static String getStr(String url, HttpHeaders headers, Map<String, Object> map) {
        String res = null;
        try {
            // 构建query参数的JSON字符串
            // 构建完整的URL
            UriComponentsBuilder uriComponentsBuilder = UriComponentsBuilder.fromHttpUrl(url);
            if (!CollectionUtils.isEmpty(map)) {
                for (Map.Entry<String, Object> e : map.entrySet()) {
                    uriComponentsBuilder.queryParam(e.getKey(), e.getValue());
                }
            }
            URI uri = uriComponentsBuilder.build().toUri();
            // 设置请求头
            if (headers == null) {
                headers = new HttpHeaders();
            }
            // 创建请求实体
            HttpEntity<String> entity = new HttpEntity<>(headers);
            // 发送GET请求并获取响应
            ResponseEntity<String> response = restTemplate.exchange(uri, HttpMethod.GET, entity, String.class);
            // 处理响应结果
            if (response.getStatusCode() == HttpStatus.OK) {
                res = response.getBody();
                log.info("请求成功 请求url->{} 请求参数->{}，响应结果->{}", url, JsonUtils.toJson(map), res);
            } else {
                log.info("请求失败 请求url->{} 请求参数->{}，状态码：{}", url, JsonUtils.toJson(map), response.getStatusCodeValue());
            }
        } catch (Exception e) {
            log.info("调用异常->", e);
        }
        return res;
    }

    public static String get(String url, HttpHeaders httpHeaders, Map<String, Object> param) {
        if (httpHeaders == null) {
            httpHeaders = new HttpHeaders();
        }
        // header填充
        HttpEntity<MultiValueMap<String, Object>> request = new HttpEntity(null, httpHeaders);
        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(url);
        ResponseEntity<String> responseEntity;
        // 如果存在參數
        if (ObjectUtils.isEmpty(param)) {
            log.info("RestHttpUtils get url={},headers={},param={}", url, httpHeaders.toString(), param);
            responseEntity = restTemplate.exchange(url, HttpMethod.GET, request, String.class);
        } else {
            for (Map.Entry<String, Object> e : param.entrySet()) {
                // 构建查询参数
                builder.queryParam(e.getKey(), e.getValue());
            }
            // 拼接好参数后的URl//test.com/url?param1={param1}&param2={param2};
            String reallyUrl = builder.build().toString();
            log.info("RestHttpUtils get url={},headers={},param={}", reallyUrl, httpHeaders.toString(), param);
            responseEntity = restTemplate.exchange(reallyUrl, HttpMethod.GET, request, String.class);
        }
        String result = responseEntity.getBody();
        log.info("RestHttpUtils get url={},headers={},param={},result={}", url, httpHeaders.toString(), param, result);
        return result;
    }

    /**
     *
     * @param url
     * @param httpHeaders
     * @param jsonData
     * @return
     */
    public static String postPlanText(String url, HttpHeaders httpHeaders, String jsonData) {
        if (httpHeaders == null) {
            httpHeaders = new HttpHeaders();
        }
        httpHeaders.add("Content-Type", "text/plain; charset=UTF-8");
        HttpEntity httpEntity = new HttpEntity(jsonData, httpHeaders);
        log.info("RestHttpUtils post url={},headers={},body={}", url, httpHeaders.toString(), jsonData);
        String result = restTemplate.postForObject(url, httpEntity, String.class);
        log.info("RestHttpUtils post url={},headers={},body={},result={}", url, httpHeaders.toString(), jsonData,
            result);
        return result;
    }

    public static String postJson(String url, String jsonData) {
        return postJson(url, null, jsonData);
    }

    public static String postJson(String url, HttpHeaders httpHeaders, String jsonData) {
        if (httpHeaders == null) {
            httpHeaders = new HttpHeaders();
        }
        httpHeaders.add("Content-Type", "application/json; charset=UTF-8");
        HttpEntity httpEntity = new HttpEntity(jsonData, httpHeaders);
        log.info("RestHttpUtils post url={},headers={},body={}", url, httpHeaders.toString(), jsonData);
        String result = restTemplate.postForObject(url, httpEntity, String.class);
        log.info("RestHttpUtils post url={},headers={},body={},result={}", url, httpHeaders.toString(), jsonData,
            result);
        return result;
    }

    public static String postBody(String url, HttpHeaders httpHeaders, String data) {
        if (httpHeaders == null) {
            httpHeaders = new HttpHeaders();
        }
        HttpEntity httpEntity = new HttpEntity(data, httpHeaders);
        log.info("RestHttpUtils post url={},headers={},body={}", url, httpHeaders.toString(), data);
        String result = restTemplate.postForObject(url, httpEntity, String.class);
        log.info("RestHttpUtils post url={},headers={},body={},result={}", url, httpHeaders.toString(), data, result);
        return result;
    }

    public static String postBody(String url, HttpHeaders httpHeaders, String jsonData, int timeout) {
        if (httpHeaders == null) {
            httpHeaders = new HttpHeaders();
        }
        HttpEntity httpEntity = new HttpEntity(jsonData, httpHeaders);
        log.info("RestHttpUtils post url={},headers={},body={}", url, httpHeaders.toString(), jsonData);
        String result = RestPatchHttpBase.newCustomRestTemplate(timeout).postForObject(url, httpEntity, String.class);
        log.info("RestHttpUtils post url={},headers={},body={},result={}", url, httpHeaders.toString(), jsonData,
            result);
        return result;
    }

    public static String postFormUrlEncode(String url, HttpHeaders headers, MultiValueMap postData) {
        if (headers == null) {
            headers = new HttpHeaders();
        }
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        HttpEntity<MultiValueMap<String, String>> request =
            new HttpEntity<MultiValueMap<String, String>>(postData, headers);
        log.info("RestHttpUtils post url={},headers={},param={}", url, headers.toString(), postData);
        ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);
        String result = response.getBody();
        log.info("RestHttpUtils post url={},headers={},param={},result={}", url, headers.toString(), postData, result);
        return result;
    }

    public static String postFormUrlEncodeForStr(String url, HttpHeaders headers, Map postData) {
        if (headers == null) {
            headers = new HttpHeaders();
        }
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        HttpEntity<String> request = new HttpEntity<String>(getParams(postData), headers);
        log.info("RestHttpUtils post url={},headers={},param={}", url, headers.toString(), postData);
        ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);
        String result = response.getBody();
        log.info("RestHttpUtils post url={},headers={},param={},result={}", url, headers.toString(), postData, result);
        return result;
    }

    private static String getParams(Map<String, String> paramsMap) {
        String params = "";
        Iterator<String> iterator = paramsMap.keySet().iterator();
        while (iterator.hasNext()) {
            String key = iterator.next();
            params += key + "=" + paramsMap.get(key) + "&";
        }
        params = params.substring(0, params.length() - 1);
        return params;
    }

    public static String postForm(String url, MultiValueMap multiValueMap) {
        return postForm(url, null, multiValueMap);
    }

    public static String postForm(String url, HttpHeaders headers, MultiValueMap multiValueMap) {
        if (headers == null) {
            headers = new HttpHeaders();
        }
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        HttpEntity<MultiValueMap<String, String>> request =
            new HttpEntity<MultiValueMap<String, String>>(multiValueMap, headers);
        log.info("RestHttpUtils post url={},headers={},param={}", url, headers.toString(), multiValueMap);
        ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);
        String result = response.getBody();
        log.info("RestHttpUtils post url={},headers={},param={},result={}", url, headers.toString(), multiValueMap,
            result);
        return result;
    }

    public static ResponseEntity<String> postFormToEntity(String url, HttpHeaders headers, MultiValueMap postData) {
        if (headers == null) {
            headers = new HttpHeaders();
        }
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        HttpEntity<MultiValueMap<String, String>> request =
            new HttpEntity<MultiValueMap<String, String>>(postData, headers);
        log.info("RestHttpUtils post url={},headers={},param={}", url, headers.toString(), postData);
        ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);
        log.info("RestHttpUtils post url={},headers={},param={},result={}", url, headers.toString(), postData,
            response.getBody());
        return response;
    }

    public static String postFile(String url, MultiValueMap multiValueMap) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        headers.setConnection("Keep-Alive");
        headers.setCacheControl("no-cache");
        HttpEntity<MultiValueMap<String, String>> request =
            new HttpEntity<MultiValueMap<String, String>>(multiValueMap, headers);
        log.info("RestHttpUtils post url={},headers={},param={}", url, headers.toString(), multiValueMap);
        ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);
        String result = response.getBody();
        log.info("RestHttpUtils post url={},headers={},param={},result={}", url, headers.toString(), multiValueMap,
            result);
        return result;
    }

    public static String postFile(String url, HttpHeaders headers, MultiValueMap<String, Object> multiValueMap) {
        if (headers == null) {
            headers = new HttpHeaders();
        }
        String result = null;

        // 设置表单数据类型
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        headers.setConnection("Keep-Alive");
        headers.setCacheControl("no-cache");

        // 创建包含文件的请求实体
        HttpEntity<MultiValueMap<String, Object>> request = new HttpEntity<>(multiValueMap, headers);

        // 记录请求日志（不打印可能包含文件内容的 multiValueMap）
        log.info("RestHttpUtils post url={}, headers={}, fileCount={}",
                url, headers.toString(), multiValueMap.size());

        try {
            // 发送请求并获取响应
            ResponseEntity<String> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    request,
                    String.class
            );

            // 检查 HTTP 状态码
            if (response.getStatusCode().is2xxSuccessful()) {
                result = response.getBody();
                log.info("RestHttpUtils post success, url={}, statusCode={}",
                        url, response.getStatusCode());
            } else {
                log.error("RestHttpUtils post failed, url={}, statusCode={}, body={}",
                        url, response.getStatusCode(), response.getBody());
            }
            return result;

        } catch (HttpStatusCodeException e) {
            log.error("RestHttpUtils post failed, url={}, statusCode={}, body={}",
                    url, e.getStatusCode(), e.getResponseBodyAsString(), e);
            throw e;
        } catch (RestClientException e) {
            log.error("RestHttpUtils post error, url={}", url, e);
            throw new RuntimeException("HTTP request error: " + e.getMessage(), e);
        }
    }


    public static String postFormUrlencoded(String url, HttpHeaders headers, Map<String, String> map) {
        String result = null;
        if (ObjectUtils.isEmpty(map)) {
            return result;
        }
        MultiValueMap<String, String> multiValueMap = new LinkedMultiValueMap<>();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            multiValueMap.add(entry.getKey(), entry.getValue());
        }
        ResponseEntity<String> response = postFormToEntity(url, headers, multiValueMap);
        result = response.getBody();
        return result;
    }

    public static String post(String url, HttpEntity httpEntity) {
        ResponseEntity<String> response = restTemplate.postForEntity(url, httpEntity, String.class);
        String result = response.getBody();
        log.info("RestHttpUtils post url={},result={}", url, result);
        return result;
    }

    public static ResponseEntity<String> postEntity(String url, HttpHeaders httpHeaders, String jsonData) {
        if (httpHeaders == null) {
            httpHeaders = new HttpHeaders();
        }
        httpHeaders.add("Content-Type", "application/json; charset=UTF-8");
        HttpEntity httpEntity = new HttpEntity(jsonData, httpHeaders);
        log.info("RestHttpUtils post url={},headers={},body={}", url, httpHeaders.toString(), jsonData);
        ResponseEntity<String> result = restTemplate.postForEntity(url, httpEntity, String.class);
        log.info("RestHttpUtils post url={},headers={},body={},result={}", url, httpHeaders.toString(), jsonData,
            result);
        return result;
    }

    private static RestTemplate newCustomRestTemplate() {
        SslClientHttpRequestFactory factory = new SslClientHttpRequestFactory();
        factory.setBufferRequestBody(false);
        factory.setReadTimeout(30000);
        factory.setConnectTimeout(30000);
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

    private static class SslClientHttpRequestFactory extends SimpleClientHttpRequestFactory {

        @Override
        protected void prepareConnection(HttpURLConnection connection, String httpMethod) throws IOException {
            if (connection instanceof HttpsURLConnection) {
                prepareHttpsConnection((HttpsURLConnection)connection);
            }
            super.prepareConnection(connection, httpMethod);
        }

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
