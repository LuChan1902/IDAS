package com.scali.common.web.exception;

import com.scali.common.base.exception.BizException;
import com.scali.common.base.result.Result;
import com.scali.common.base.result.ResultCode;
import cn.hutool.core.collection.CollectionUtil;
import io.netty.util.internal.StringUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author： 乐哥聊编程(全平台同号)
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ResponseStatus(HttpStatus.OK)
    @ExceptionHandler(IllegalArgumentException.class)
    public <T> Result<T> handleIllegalArgumentException(IllegalArgumentException e) {
        log.error("非法参数异常，异常原因：{}", e.getMessage(), e);
        return Result.failed(e.getMessage());
    }


    @ResponseStatus(HttpStatus.OK)
    @ExceptionHandler(BizException.class)
    public <T> Result<T> handleIllegalArgumentException(BizException e) {
        return Result.failed(e.getResultCode());
    }

    @ResponseStatus(HttpStatus.OK)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public <T> Result<T> handleIllegalArgumentException(MethodArgumentNotValidException e) {
        List<FieldError> fieldErrors = e.getBindingResult().getFieldErrors();
        String errorMsg = null;
        if (CollectionUtil.isNotEmpty(fieldErrors)) {
            List<String> msgList = fieldErrors.stream().map(FieldError::getDefaultMessage).collect(Collectors.toList());
            errorMsg = StringUtil.join(",",msgList).toString();
        }
        return Result.failed(ResultCode.PARAM_ERROR, errorMsg);
    }
}
