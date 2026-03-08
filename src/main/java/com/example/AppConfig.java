package com.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ComponentScan;

import java.time.LocalDate;

/**
 * Java Configuration class for Spring.
 * Uses @Configuration to indicate this is a source of bean definitions.
 * Uses @ComponentScan to enable component scanning in the specified package.
 */
@Configuration
@ComponentScan(basePackages = "com.example")
public class AppConfig {
    
    /**
     * Explicitly define a Certification bean (optional as @Component also works).
     * This demonstrates the use of @Bean for explicit bean configuration.
     */
    @Bean
    public Certification certification() {
        return new Certification(101, "AWS Solutions Architect", LocalDate.of(2024, 6, 15));
    }
}

