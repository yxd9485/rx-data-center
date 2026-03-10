package com.rxzh.data.config.filter;

import org.apache.dubbo.common.constants.CommonConstants;
import org.apache.dubbo.common.extension.Activate;
import org.apache.dubbo.rpc.Filter;
import org.apache.dubbo.rpc.Invocation;
import org.apache.dubbo.rpc.Invoker;
import org.apache.dubbo.rpc.Result;
import org.apache.dubbo.rpc.RpcException;
import org.apache.dubbo.rpc.service.GenericService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;


@Activate(group = {CommonConstants.CONSUMER})
public class AccessLogFilter implements Filter {
    private static final Logger logger = LoggerFactory.getLogger(AccessLogFilter.class);

    @Override
    public Result invoke(Invoker<?> invoker, Invocation invocation) throws RpcException {
        logger.info("dubbo request, url={}, InterfaceName={}, MethodName={}, Parameter={}",
            invocation.getInvoker().getUrl().getAddress(), invocation.getInvoker().getInterface().getName(),
            invocation.getMethodName(), invocation.getArguments());

        long startTime = System.currentTimeMillis();
        Result result = invoker.invoke(invocation);
        long elapsed = System.currentTimeMillis() - startTime;

        if (result.hasException() && invoker.getInterface() != GenericService.class) {
            logger.error("dubbo 执行异常!!!");
        } else {
            try {
                logger.info("dubbo response, InterfaceName={}, MethodName={}, Response={}, SpendTime={}",
                    invocation.getInvoker().getInterface().getName(), invocation.getMethodName(),
                    new ObjectMapper().writeValueAsString(result.getValue()), elapsed);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }
        }

        return result;
    }
}
