package com.rxzh.data.config;

import ch.qos.logback.core.PropertyDefinerBase;
import org.apache.commons.lang3.SystemUtils;

/**
 * description: 日志落磁盘<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2024/9/30 14:16
 */
@SuppressWarnings({"unused"})
public class LogPathConfiguration extends PropertyDefinerBase {
    private static final String DEFAULT_LOG_PATH = "/data/log/java_web";

    @Override
    public String getPropertyValue() {
        return SystemUtils.IS_OS_WINDOWS || SystemUtils.IS_OS_MAC ? System.getProperty("user.home") + DEFAULT_LOG_PATH
            : DEFAULT_LOG_PATH;
    }
}
