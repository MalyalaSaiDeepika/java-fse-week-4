package com.cognizant.resiliencegateway.config;

import org.springframework.cloud.circuitbreaker.resilience4j.Resilience4JConfigBuilder;
import org.springframework.cloud.client.circuitbreaker.Customizer;
import org.springframework.cloud.circuitbreaker.resilience4j.ReactiveResilience4JCircuitBreakerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
public class ResilienceConfig {

    @Bean
    public Customizer<ReactiveResilience4JCircuitBreakerFactory> defaultCustomizer() {
        return factory -> factory.configureDefault(id ->
                new Resilience4JConfigBuilder(id)
                        .circuitBreakerConfig(
                                io.github.resilience4j.circuitbreaker.CircuitBreakerConfig.custom()
                                        .failureRateThreshold(50)
                                        .waitDurationInOpenState(Duration.ofSeconds(5))
                                        .slidingWindowSize(10)
                                        .build()
                        )
                        .build()
        );
    }
}