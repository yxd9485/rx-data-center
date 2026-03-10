package com.rxzh.data.manage.util.oppo;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.google.common.hash.Hashing;
import com.google.common.io.BaseEncoding;
import com.rxzh.data.dto.oppo.req.OppoApiMetaInfo;
import com.rxzh.data.dto.oppo.resp.OppoApiResponse;
import com.rxzh.data.dto.oppo.resp.OppoReportPageResp;
import com.rxzh.data.manage.exception.oppo.OppoApiException;
import com.rxzh.data.utils.JsonUtils;
import com.rxzh.data.utils.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;

import javax.validation.constraints.NotNull;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

@Slf4j
public class OppoUtil {

    private static final HttpClient client = HttpClient.newBuilder()
            .version(HttpClient.Version.HTTP_1_1)
            .connectTimeout(Duration.ofSeconds(30))
            .build();


    private static String generateToken(String apiId, String apiKey, String ownerId, int timestamp) {

        String sign = Hashing.sha1().hashString(apiId + apiKey + timestamp, Charset.defaultCharset()).toString();

        return BaseEncoding.base64().encode((ownerId + "," + apiId + "," + timestamp + "," + sign).getBytes());

    }

    public static int unixTime() {
        return Math.toIntExact(Duration.ofMillis(System.currentTimeMillis()).toSeconds());
    }

    /**
     * 如果需要拿到api返回，则可以捕获VivoApiException
     *
     * @param url
     * @param clazz
     * @param <T>
     * @return
     */
    public static <T> OppoReportPageResp<T> doReportPostJson (
            String url, Class<T> clazz, Object jsonBody, OppoApiMetaInfo metaInfo) throws OppoApiException {

        TypeFactory typeFactory = JsonUtils.defaultTypeFactory();
        JavaType javaType = typeFactory
                .constructParametricType(OppoApiResponse.class,
                        typeFactory.constructParametricType(OppoReportPageResp.class, clazz));

        String reqJson = JsonUtils.toJson(jsonBody);
        HttpRequest request = HttpRequest.newBuilder()
                .method(HttpMethod.POST.name(), StringUtils.isNotBlank(reqJson)
                        ? HttpRequest.BodyPublishers.ofString(reqJson) : HttpRequest.BodyPublishers.noBody())
                .uri(URI.create(url))
                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .header(HttpHeaders.AUTHORIZATION, buildAuthHeader(metaInfo))
                .build();
        String respStr;
        try {
            log.debug("请求Oppo API url:[{}] req_body:{}", url, reqJson);
            respStr = executeWithString(request);
            log.debug("请求Oppo API url:[{}] req_body:{} resp_body:{}", url, reqJson, respStr);
        } catch (IOException | InterruptedException e) {
            log.error("请求Oppo API失败 url:[{}] req_body:{}", url, reqJson, e);
            throw new RuntimeException(e);
        }
        OppoApiResponse<OppoReportPageResp<T>> result = null;
        try {
            result = JsonUtils.toObjThrowException(respStr, javaType);
        } catch (JsonProcessingException e) {
            log.error("解析oppo api失败 url:[{}] resp_body:{}", url, respStr, e);
            throw new RuntimeException(e);
        }
        if (!result.isSuccess()){
            throw new OppoApiException(result);
        }
        return result.getData();
    }

    private static String executeWithString(@NotNull HttpRequest request) throws IOException, InterruptedException {
        HttpResponse<String> resp = client.send(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        return resp.body();
    }

    public static String buildAuthHeader(OppoApiMetaInfo metaInfo) {
        return "Bearer " + generateToken(metaInfo.getApiId(), metaInfo.getApiKey(), metaInfo.getOwnerId(), unixTime());
    }
}


