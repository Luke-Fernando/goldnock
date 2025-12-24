package com.goldnock.platform;

import org.springframework.boot.security.autoconfigure.web.servlet.PathRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .headers(headers -> headers.frameOptions(frame -> frame.disable()))
                .authorizeHttpRequests(auth -> auth
                        // Use a broader matcher to ensure all console assets (js/css) are included
                        .requestMatchers("/h2-console/**").permitAll()
                        .requestMatchers("/books/**").permitAll()
                        .anyRequest().permitAll()
                );
        return http.build();
    }

    public SecurityConfig() {
        System.out.println("DEBUG: SecurityConfig Loaded!");
    }
}

