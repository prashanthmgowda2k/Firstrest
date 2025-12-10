package com.example.first_test.advice;

public class InvalidValueException  extends RuntimeException{

    public InvalidValueException(String message){
        super(message);
    }
}
