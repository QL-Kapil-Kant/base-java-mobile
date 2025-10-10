package com.ql.base_java_mobile.exception;

import com.ql.base_java_mobile.payload.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            String message = error.getDefaultMessage();
            errors.put(fieldName, message);
        });
        log.error("Validation errors: {}", errors);
        return new ResponseEntity<>(ApiResponse.builder().data(errors).code(400).build(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ApiResponse> handleBadCredentialsException(BadCredentialsException ex) {
        log.error("BadCredentialsException occurred: {}", ex.getMessage(), ex);
        return new ResponseEntity<>(ApiResponse.builder().code(452).build(),HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<ApiResponse> handleNoHandlerFoundException(NoHandlerFoundException ex){
        log.error("NoHandlerFoundException occurred: {}", ex.getMessage(), ex);
        return new ResponseEntity<>(ApiResponse.builder().code(404).build(),HttpStatus.NOT_FOUND);
    }


    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ApiResponse> handleMethodNotSupported(HttpRequestMethodNotSupportedException ex) {
        log.error("HttpRequestMethodNotSupportedException occurred: {}", ex.getMessage(), ex);
        return new ResponseEntity<>(ApiResponse.builder().code(453).build(), HttpStatus.METHOD_NOT_ALLOWED);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiResponse> handleRuntimeException(RuntimeException ex) {
        log.error("RuntimeException occurred: {}", ex.getMessage(), ex);
        return new ResponseEntity<>(ApiResponse.builder().code(500).data(ex.getMessage()).build(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(BaseApplicationException.class)
    public ResponseEntity<ApiResponse> handleBaseApplicationException(BaseApplicationException ex){
        log.error("BaseApplicationException occurred :{}", ex.getMessage(), ex);
        return new ResponseEntity<>(ApiResponse.builder().code(ex.getErrorCode()).build(), HttpStatus.BAD_REQUEST);
    }

}

