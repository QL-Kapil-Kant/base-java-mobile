package com.ql.base_java_mobile.exception;

import org.springframework.http.HttpStatus;

public abstract class BaseApplicationException extends RuntimeException {

    public BaseApplicationException(String message) {
        super(message);
    }

    public BaseApplicationException(String message, Throwable cause) {
        super(message, cause);
    }

    public abstract int getErrorCode();

    public abstract HttpStatus getHttpStatus();

}
