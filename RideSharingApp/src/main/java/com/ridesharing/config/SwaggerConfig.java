package com.ridesharing.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * OpenAPI/Swagger configuration for API documentation.
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .servers(List.of(
                        new Server().url("http://localhost:8080").description("Development Server"),
                        new Server().url("https://api.ridesharing.com").description("Production Server")
                ))
                .info(new Info()
                        .title("Ride Sharing API")
                        .version("1.0.0")
                        .description("Comprehensive REST API for ride sharing application. Perfect for learning system design and building scalable applications.")
                        .contact(new Contact()
                                .name("Ride Sharing Team")
                                .email("support@ridesharing.com")
                                .url("https://ridesharing.com"))
                        .license(new License()
                                .name("MIT")
                                .url("https://opensource.org/licenses/MIT")));
    }
}
