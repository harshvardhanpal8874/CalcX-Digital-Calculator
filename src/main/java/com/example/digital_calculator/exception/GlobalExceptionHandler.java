package com.example.digital_calculator.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DividedByZero.class)
    public String DividedByZero(DividedByZero dividedByZero)
    {
        return "Cannot divide by zero";
    }
}
