package com.substring.foodie.dto;

import org.springframework.http.HttpStatus;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Builder
public class ErrorResponse {

    private String message;
    private HttpStatus status; 


    
}
