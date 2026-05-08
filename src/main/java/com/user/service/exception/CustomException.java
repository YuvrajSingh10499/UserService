package com.user.service.exception;

public class CustomException extends RuntimeException{

    public CustomException(){
        super("Resource not Found at server !!");
    }

    public CustomException(String msg){
        super(msg);
    }
}
