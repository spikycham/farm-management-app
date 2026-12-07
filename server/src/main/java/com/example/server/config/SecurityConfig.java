package com.example.server.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    public PasswordEncoder passwordEncoder() {
        // TODO: This generated password is for development use only. Your security configuration must be updated before running your application in production.
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable());
            // .authorizeHttpRequests(auth ->
            //     auth
            //         .requestMatchers(
            // "/api/auth/login",
            //             "/api/auth/state"
            //         )
            //         .permitAll()
            //         .anyRequest().authenticated()
            // )
            // .sessionManagement(session -> 
            //     session.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
            // );
        return http.build();
    }
}
