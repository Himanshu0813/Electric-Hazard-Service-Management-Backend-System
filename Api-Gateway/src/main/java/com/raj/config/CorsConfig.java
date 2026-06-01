package com.raj.config;

import java.util.Arrays;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.reactive.CorsWebFilter;
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;

@Configuration
public class CorsConfig {

    @Bean
    public CorsWebFilter corsWebFilter() {

        CorsConfiguration config = new CorsConfiguration();

        // Allow frontend origin (change this later for production)
        config.setAllowedOrigins(Arrays.asList("http://localhost:3000"));

        // Allow all methods (GET, POST, PUT, DELETE...)
        config.setAllowedMethods(Arrays.asList("*"));

        //  Allow all headers
        config.setAllowedHeaders(Arrays.asList("*"));

        // Allow cookies / auth session (IMPORTANT for OAuth2 login)
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration("/**", config);

        return new CorsWebFilter(source);
    }
}