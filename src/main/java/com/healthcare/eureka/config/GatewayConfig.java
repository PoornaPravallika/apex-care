package com.healthcare.eureka.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.healthcare.eureka.security.JwtAuthenticationFilter;

@Configuration
public class GatewayConfig {

    private final JwtAuthenticationFilter jwtFilter;

    public GatewayConfig(JwtAuthenticationFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public RouteLocator customRoutes(
            RouteLocatorBuilder builder) {

        return builder.routes()

                .route("patient-service", route -> route
                        .path("/patients/**")
                        .filters(filter -> filter
                                .filter(jwtFilter.apply(new Object())))
                        .uri("lb://PATIENT-SERVICE"))

                .route("appointment-service", route -> route
                        .path("/appointments/**")
                        .filters(filter -> filter
                                .filter(jwtFilter.apply(new Object())))
                        .uri("lb://APPOINTMENT-SERVICE"))

                .route("auth-service", route -> route
                        .path("/auth/**")
                        .uri("lb://AUTH-SERVICE"))

                .build();
    }
}