package com.crrs.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Swagger/OpenAPI Configuration
 * 
 * Swagger automatically generates API documentation
 * based on annotations in controllers.
 * 
 * Access: http://localhost:8080/swagger-ui.html
 */
@Configuration
public class SwaggerConfig {
    
    /**
     * OpenAPI Configuration
     * 
     * Defines general API information:
     * - Title
     * - Description
     * - Version
     * - Contact
     */
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("Conference Room Reservation System API")
                .description("API for managing conference room reservations")
                .version("1.0.0")
                .contact(new Contact()
                    .name("CRRS Team")
                    .email("support@crrs.com")
                    .url("https://crrs.example.com")));
    }
}
