package com.example.first_test.advice;

import com.example.first_test.handler.MyErrorRespose;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
//import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.util.HashMap;
import java.util.Map;

//@RestControllerAdvice
public class MyRestExceptionHandler {

    @ExceptionHandler (value= {MethodArgumentNotValidException.class})
    @ResponseStatus  (HttpStatus.BAD_REQUEST)

    public ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
        System.out.println("From MANVE");
        Map<String,String> errorMap = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach( error -> {
            errorMap.put(error.getField(),
                    error.getDefaultMessage());
        });
        return   ResponseEntity.status(400).body(errorMap);
    }

    protected ResponseEntity<Object> handleHttpMediaTypeNotSupported(
            HttpMediaTypeNotSupportedException ex, HttpHeaders headers, HttpStatus status, WebRequest request) {
        System.out.println("from metns");
        MyErrorRespose errorResponse = new MyErrorRespose("Unsupported Media Type", ex.getMessage());

        return new ResponseEntity<>(errorResponse, HttpStatus.UNSUPPORTED_MEDIA_TYPE);
    }

}
