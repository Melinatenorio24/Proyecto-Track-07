package com.ids.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ApiGatewayApplication {
    public static void main(String[] args) {
       System.setProperty("spring.cloud.compatibility-verifier.enable", "false");
       SpringApplication.run(ApiGatewayApplication.class, args);
    }
}
