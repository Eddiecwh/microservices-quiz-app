package com.eddie.api_gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

import static org.springframework.cloud.gateway.server.mvc.filter.LoadBalancerFilterFunctions.lb;
import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;
import static org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions.http;

@Configuration
public class GatewayConfig {

    @Bean
    public RouterFunction<ServerResponse> quizServiceRoute() {
        return route("quiz-service")
                .GET("/quiz/**", http())
                .filter(lb("QUIZ-SERVICE"))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> questionServiceRoute() {
        return route("question-service")
                .GET("/question/**", http())
                .filter(lb("QUESTION-SERVICE"))
                .build();
    }
}
