package com.example.ecommorderservice.clients;

import feign.Logger;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class feignClientConfig {

    @Bean
    public Logger.Level feignLoggerLevel1(){
        return Logger.Level.FULL;
    }

}
