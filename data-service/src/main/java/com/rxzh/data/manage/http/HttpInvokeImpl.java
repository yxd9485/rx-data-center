package com.rxzh.data.manage.http;

import com.fasterxml.jackson.core.type.TypeReference;
import com.rxzh.data.utils.JsonUtils;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.util.MultiValueMap;

import java.util.Map;

/**
 * description: http 调用 <br/>
 *
 * @author XiaoDong.Yang
 * @date: 2024/9/27 20:56
 */
@Component
public class HttpInvokeImpl implements HttpInvoke {

    @Override
    public byte[] postProtoInvoke(String url, byte[] request) {
        return RestHttpBase.postProto(url, request, null);
    }

    @Override
    public String getInvoke(String url, Map<String, Object> param,HttpHeaders httpHeaders) {
        return RestHttpBase.get(url, httpHeaders, param);
    }

    @Override
    public String postPlanText(String url, String jsonStr) {
        return RestHttpBase.postPlanText(url, null, jsonStr);
    }

    @Override
    public String postJson(String url, HttpHeaders httpHeaders, String jsonData) {
        return RestHttpBase.postJson(url,httpHeaders,jsonData);
    }

    @Override
    public String postForm(String url, String data,HttpHeaders httpHeaders) {
        Map<String, String> obj = JsonUtils.toObj(data, new TypeReference<Map<String, String>>() {});
        if (httpHeaders == null) {
            httpHeaders = new HttpHeaders();
        }
        return RestHttpBase.postFormUrlencoded(url, httpHeaders, obj);
    }

    @Override
    public String getStr(String url,HttpHeaders headers,Map<String,Object> map) {
        return RestHttpBase.getStr(url,headers,map);
    }

    @Override
    public String postFile(String url, HttpHeaders headers, MultiValueMap multiValueMap) {
        return RestHttpBase.postFile(url,headers,multiValueMap);
    }

}
