package com.ql.base_java_mobile.exception;

import org.springframework.http.HttpStatus;

public class OtpNotFoundException extends BaseApplicationException{

    private final int errorCode;
    private final HttpStatus httpStatus = HttpStatus.BAD_REQUEST;

    public OtpNotFoundException(String message, int errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    public OtpNotFoundException(String message,int errorCode, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }

    @Override
    public int getErrorCode() {
        return errorCode;
    }

    @Override
    public HttpStatus getHttpStatus() {
        return httpStatus;
    }
}
