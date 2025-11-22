package com.example.DevLabApplication.infrastructure.config;


import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI devLabOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Dev Lab API")
                        .description("Laboratório de arquitetura hexagonal, cache, testes, etc.")
                        .version("v1"));
    }
}
