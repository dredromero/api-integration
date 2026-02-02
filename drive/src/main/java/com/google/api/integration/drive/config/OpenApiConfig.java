package com.google.api.integration.drive.config;

import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("Google Drive API Hexagonal")
                .version("1.0")
                .description("API for interacting with Google Drive using Hexagonal Architecture"));
    }
}
