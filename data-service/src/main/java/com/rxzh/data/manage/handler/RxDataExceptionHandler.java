package com.rxzh.data.manage.handler;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.rxzh.data.dto.base.BaseResponse;
import com.rxzh.data.manage.enums.RespStatusEnum;
import com.rxzh.data.manage.exception.RxDataException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Primary;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.BindException;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.stream.Collectors;

/**
 * description: 支付异常统一处理<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2024/10/2 14:43
 */
@Slf4j
@Primary
@ControllerAdvice(basePackages = {"com.rxzh.data.manage"})
public class RxDataExceptionHandler {

    @ResponseBody
    @ExceptionHandler(RxDataException.class)
    private BaseResponse<?> rxDataException(RxDataException e) {
        log.warn("paymentException:", e);
        return new BaseResponse<>(e.getCode(), e.getMessage());
    }

    @ResponseBody
    @ExceptionHandler(BindException.class)
    public BaseResponse<?> bindException(BindException bindException) {
        log.warn("bindException:", bindException);
        List<ObjectError> allErrors = bindException.getAllErrors();
        List<String> errorList = allErrors.stream().map(ObjectError::getDefaultMessage).collect(Collectors.toList());
        return new BaseResponse<>(RespStatusEnum.FAILURE.getValue(), String.join("\n", errorList));
    }

    @ResponseBody
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public BaseResponse<?> missingServletRequestParameterException(
        MissingServletRequestParameterException missingServletRequestParameterException) {
        log.warn("missingServletRequestParameterException:", missingServletRequestParameterException);
        String msg = missingServletRequestParameterException.getMessage();
        return new BaseResponse<>(RespStatusEnum.FAILURE.getValue(), msg);
    }

    @ResponseBody
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public BaseResponse<?>
        httpMessageNotReadableException(HttpMessageNotReadableException httpMessageNotReadableException) {
        log.warn("httpMessageNotReadableException:", httpMessageNotReadableException);
        Throwable ex = httpMessageNotReadableException.getCause();
        if (ex instanceof MismatchedInputException) {
            MismatchedInputException ifException = (MismatchedInputException)ex;
            List<JsonMappingException.Reference> paths = ifException.getPath();
            if (!CollectionUtils.isEmpty(paths)) {
                String fieldName = paths.get(paths.size() - 1).getFieldName();
                String msg = fieldName + "中字符格式需符合" + ifException.getTargetType().getSimpleName() + "规则";
                log.warn("httpMessageNotReadableException response:{}", msg);
                return new BaseResponse<>(RespStatusEnum.ARGUMENT_NOT_VALID.getValue(), msg);
            }
        } else if (ex instanceof JsonMappingException) {
            List<JsonMappingException.Reference> paths = ((JsonMappingException)ex).getPath();
            if (!CollectionUtils.isEmpty(paths)) {
                String fieldName = paths.get(paths.size() - 1).getFieldName();
                String msg = fieldName + "中格式不符合业务规则";
                log.warn("JsonMappingException response:{}", msg);
                return new BaseResponse<>(RespStatusEnum.ARGUMENT_NOT_VALID.getValue(), msg);
            }
        } else if (ex instanceof JsonParseException) {
            String fieldName = ((JsonParseException)ex).getProcessor().getParsingContext().getCurrentName();
            String msg = fieldName + "中格式不符合业务规则";
            log.warn("JsonParseException response:{}", msg);
            return new BaseResponse<>(RespStatusEnum.ARGUMENT_NOT_VALID.getValue(), msg);
        }
        return new BaseResponse<>(RespStatusEnum.ARGUMENT_NOT_VALID.getValue(),
            httpMessageNotReadableException.getMessage());
    }

    @ResponseBody
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public BaseResponse<?> validException(MethodArgumentNotValidException validException) {
        log.warn("validException:", validException);
        List<ObjectError> allErrors = validException.getBindingResult().getAllErrors();
        List<String> errorList = allErrors.stream().map(ObjectError::getDefaultMessage).collect(Collectors.toList());
        return new BaseResponse<>(RespStatusEnum.ARGUMENT_NOT_METHOD.getValue(), String.join("\n", errorList));
    }

}
