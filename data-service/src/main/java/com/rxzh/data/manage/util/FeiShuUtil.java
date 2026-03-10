package com.rxzh.data.manage.util;

import com.rxzh.data.manage.http.HttpInvoke;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2025/2/17 12:23
 */
@Component
@Slf4j
public class FeiShuUtil {

    @Autowired
    private HttpInvoke httpInvoke;



    private String sendQttKsClickMessage = "{\n" +
            "    \"msg_type\": \"interactive\",\n" +
            "    \"card\": {\n" +
            "        \"config\": {\n" +
            "            \"wide_screen_mode\": true,\n" +
            "            \"enable_forward\": true\n" +
            "        },\n" +
            "        \"header\": {\n" +
            "            \"title\": {\n" +
            "                \"content\": \"趣头条快手点击补偿记录\",\n" +
            "                \"tag\": \"plain_text\"\n" +
            "            }\n" +
            "        },\n" +
            "        \"elements\": [\n" +
            "            {\n" +
            "                \"tag\": \"div\",\n" +
            "                \"text\": {\n" +
            "                    \"content\": \"企业名称：%s\",\n" +
            "                    \"tag\": \"lark_md\"\n" +
            "                }\n" +
            "            },\n" +
            "            {\n" +
            "                \"tag\": \"div\",\n" +
            "                \"text\": {\n" +
            "                    \"content\": \"补偿点击数：%s\",\n" +
            "                    \"tag\": \"lark_md\"\n" +
            "                }\n" +
            "            },\n" +
            "            {\n" +
            "                \"tag\": \"div\",\n" +
            "                \"text\": {\n" +
            "                    \"content\": \"执行开始时间：%s\",\n" +
            "                    \"tag\": \"lark_md\"\n" +
            "                }\n" +
            "            },\n" +
            "            {\n" +
            "                \"tag\": \"div\",\n" +
            "                \"text\": {\n" +
            "                    \"content\": \"执行结束时间：%s\",\n" +
            "                    \"tag\": \"lark_md\"\n" +
            "                }\n" +
            "            },\n" +
            "            {\n" +
            "                \"tag\": \"div\",\n" +
            "                \"text\": {\n" +
            "                    \"content\": \"异常信息：%s\",\n" +
            "                    \"tag\": \"lark_md\"\n" +
            "                }\n" +
            "            }\n" +
            "        ]\n" +
            "    }\n" +
            "}";

    public void sendQttKsClickMessage(String companyId,String clickCount,String startTime,String endTime,String eMsg) {
        String message = String.format(sendQttKsClickMessage, companyId, clickCount,startTime,endTime,eMsg);
        String url = "https://open.feishu.cn/open-apis/bot/v2/hook/b9d09017-721f-4d08-af0a-beb770c878c3";
        String res = httpInvoke.postJson(url, null, message);
        log.info("调用飞书趣头条点击上报记录推送响应->{}",res);
    }
}
