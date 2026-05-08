package com.user.service.exception;

import com.user.service.payload.ApiResponse;
import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Data
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomException.class)
    public ResponseEntity<ApiResponse> resourceNotFoundHandller(CustomException ex){

        String message = ex.getMessage();
//        ApiResponse response = new ApiResponse.Builder().message(message).success(true).status(HttpStatus.NOT_FOUND).build();
        ApiResponse response =  ApiResponse.builder().message(message).success(true).status(HttpStatus.NOT_FOUND).build();

        return new ResponseEntity<ApiResponse>(response,HttpStatus.NOT_FOUND);

    }
}
