package com.example.Loan.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class AuthServiceConfig {

    @Bean
    public RestClient authServiceClient(@Value("${auth.service.url}") String authServiceUrl) {
        return RestClient.builder()
            .baseUrl(authServiceUrl)
            .defaultHeader("Content-Type", "application/json")
            .build();
    }
}
