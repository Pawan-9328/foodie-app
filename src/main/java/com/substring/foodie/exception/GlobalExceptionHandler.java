package com.substring.foodie.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.substring.foodie.dto.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleException(ResourceNotFoundException ex){
     ErrorResponse messageOb =  ErrorResponse.builder()
       .message(ex.getMessage())
       .status(HttpStatus.NOT_FOUND)
       .build();
       return new ResponseEntity<>(messageOb, HttpStatus.NOT_FOUND);
    }
}
