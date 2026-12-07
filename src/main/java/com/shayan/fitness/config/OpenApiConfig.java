package com.shayan.fitness.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Fitness Tracker API")
                        .version("1.0.0")
                        .description("A fitness tracking and recommendation platform built with Java 21, Spring Boot, Spring Security, JWT, Spring Data JPA and MySQL. Provides user authentication, activity tracking and personalized fitness recommendation management.")
                        .contact(new Contact()
                                .name("Shayan Arshi")
                                .email("arshishayan@gmail.com")
                                .url("https://github.com/Shayanarshi/fitness-tracker")));
    }
}