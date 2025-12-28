package com.scali.auth.exception;

import com.scali.common.base.result.Result;
import com.scali.common.base.result.ResultCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.common.exceptions.InvalidGrantException;
import org.springframework.security.oauth2.common.exceptions.UnsupportedGrantTypeException;
import org.springframework.security.oauth2.provider.error.WebResponseExceptionTranslator;
//暂不使用
@Slf4j
public class CustomWebResponseExceptionTranslator implements WebResponseExceptionTranslator {

    @Override
    public ResponseEntity<Result> translate(Exception e) throws Exception {
        ResultCode returnCode = ResultCode.SYSTEM_EXECUTION_ERROR;
        if(e instanceof UnsupportedGrantTypeException){
            returnCode = ResultCode.UNSUPPORTED_GRANT_TYPE;
            //用户名或密码异常
        }else if(e instanceof InvalidGrantException){
            returnCode = ResultCode.USERNAME_OR_PASSWORD_ERROR;
        }
        Result failResponse = Result.failed(returnCode);
        return new ResponseEntity<>(failResponse, HttpStatus.valueOf( HttpStatus.UNAUTHORIZED.value()));
    }

}