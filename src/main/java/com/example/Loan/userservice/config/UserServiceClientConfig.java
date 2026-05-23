package com.example.Loan.userservice.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class UserServiceClientConfig {

    @Value("${user-service.url}")
    private String userServiceUrl;

    @Value("${internal.service.secret}")
    private String internalSecret;

    @Bean(name = "userServiceRestClient")
    public RestClient userServiceRestClient() {
        return RestClient.builder()
            .baseUrl(userServiceUrl)
            .defaultHeader("X-Internal-Service-Secret", internalSecret)
            .build();
    }
}
