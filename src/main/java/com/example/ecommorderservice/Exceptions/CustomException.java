package com.example.ecommorderservice.Exceptions;

public class CustomException extends RuntimeException{

    public CustomException(String msg)
    {
        
        super("exception occured");
    }
}
