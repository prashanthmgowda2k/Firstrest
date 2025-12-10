package com.example.first_test.handler;

import java.util.Date;

public class MyErrorRespose {

    private String message;
    private String errorCode;
    private Date time;

    private Object details;

    public MyErrorRespose(String message, Object details) {
        this.message = message;
        this.details = details;
    }

        public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Date getTime() {
        return time;
    }

    public void setTime(Date time) {
        this.time = time;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }
}
