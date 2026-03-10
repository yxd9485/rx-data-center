package com.rxzh.data.manage.http;

import org.springframework.http.HttpHeaders;
import org.springframework.util.MultiValueMap;

import java.util.Map;

/**
 * description: http 调用<br/>
 *
 * @author: XiaoDong.Yang
 * @date: 2024/9/27 19:24
 */
public interface HttpInvoke {

    /**
     * protobuf 格式数据 Post 请求
     * 
     * @param url
     * @param request
     * @return
     */
    byte[] postProtoInvoke(String url, byte[] request);

    /**
     * get 请求
     * 
     * @param url
     * @param param
     * @return
     */
    String getInvoke(String url, Map<String, Object> param,HttpHeaders httpHeaders);

    /**
     * planText
     * 
     * @param url
     * @param jsonStr
     * @return
     */
    String postPlanText(String url, String jsonStr);


    String postJson(String url, HttpHeaders httpHeaders, String jsonData);

    String postForm(String url, String jsonStr, HttpHeaders httpHeaders);

    String getStr(String url,HttpHeaders headers,Map<String,Object> map);

    String postFile(String url, HttpHeaders headers, MultiValueMap multiValueMap);



}
