package com.example.mscourierservice.controller;

import com.example.mscourierservice.exceptions.CourierNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ResponseStatus(NOT_FOUND)
    @ExceptionHandler(CourierNotFoundException.class)
    public ErrorResponse handleException(CourierNotFoundException ex) {
        return new ErrorResponse("courier.not.found" , ex.getMessage());
    }


}
