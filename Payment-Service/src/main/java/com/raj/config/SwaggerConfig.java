package com.raj.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI paymentServiceOpenAPI() {

        return new OpenAPI()

                .info(new Info()
                        .title("Payment-Service API")
                        .description("Payment Service APIs for Electrician Booking System")
                        .version("1.0")

                        .contact(new Contact()
                                .name("Himanshu Raj")
                                .email("himanshu@gmail.com"))

                        .license(new License()
                                .name("Open Source")
                                .url("https://opensource.org/licenses/MIT")))

                .externalDocs(new ExternalDocumentation()
                        .description("Project Documentation")
                        .url("https://github.com"));
    }

}