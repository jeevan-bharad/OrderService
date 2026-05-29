package com.example.ecommorderservice.clients;

import com.example.ecommorderservice.Exceptions.CustomErrorDecoder;
import feign.*;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;
import java.util.UUID;

@Configuration
public class InventoryClientConfig {

    @Bean
    public Logger.Level feignLoggerLevel(){
        return Logger.Level.FULL;
    }

    /*@Bean
    public Request.Options options()
    {
        return new Request.Options(Duration.ofMillis(3000),Duration.ofMillis(5000),true);
    }
    @Bean
    public Retryer retry()
    {
        return new Retryer.Default(1L,2L,3);
    }

    @Bean
    public RequestInterceptor interceptor()
    {
        return requestTemplate -> {
        requestTemplate.header("x-corr-id", UUID.randomUUID().toString());
        };
    }*/
/*
    @Bean
    public ErrorDecoder errorDecoder()
    {
        return  new CustomErrorDecoder();
    }*/




}
