package com.example.annotations.demo;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice //used to handle errors in one central place
//whenever we throw an exception in any of our APIs, eventually it will come to this class and we will provide the handling methods here only
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class) //used to handle specific exceptions and define what response should be returned
    @ResponseStatus(HttpStatus.NOT_FOUND) //sets the HTTP status code which should be returned when a specific exception is thrown
    public String handleExceptions(Exception e){
        return e.getMessage();
    }
}
