package com.example.ecommorderservice.Exceptions;

import feign.Response;
import feign.codec.ErrorDecoder;

public class CustomErrorDecoder implements ErrorDecoder {
    @Override
    public Exception decode(String s, Response response) {
        if(response.status()==404)
        {
            return new RuntimeException("Product not found");
        }
        return new RuntimeException("Generic exception "+response.status());
    }
}
