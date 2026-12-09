package com.example.ecommorderservice.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    
    @Bean
    public RestClient  getrestClient()
    {
        return  RestClient.create();
    }
}
