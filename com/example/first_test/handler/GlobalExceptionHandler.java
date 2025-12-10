package com.example.first_test.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

//@RestControllerAdvice
public class GlobalExceptionHandler{

    @ExceptionHandler(value= {IllegalArgumentException.class})
    @ResponseStatus(HttpStatus.BAD_REQUEST)

    public ResponseEntity<Map<String, MyErrorRespose>> handleHandler(IllegalArgumentException ex){
        MyErrorRespose response= new MyErrorRespose("method not allowed", ex.getMessage());
        response.setMessage(ex.getMessage( ));
        response.setTime(new Date());
//        response.setTime(new)

        Map<String,MyErrorRespose> errorMap=new HashMap<>();
        errorMap.put("error", response);
        return ResponseEntity.status(400).body(errorMap);
    }
}
