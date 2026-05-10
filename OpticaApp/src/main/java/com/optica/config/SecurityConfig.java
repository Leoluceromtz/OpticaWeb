package com.optica.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // Deshabilitar CSRF completamente
            .csrf(AbstractHttpConfigurer::disable)
            
            // Configurar autorización de peticiones
            .authorizeHttpRequests(auth -> auth
                // Permitir TODAS las peticiones a /api/** sin autenticación
                .requestMatchers("/api/**").permitAll()
                // Cualquier otra petición también se permite (para desarrollo)
                .anyRequest().permitAll()
            );
        
        return http.build();
    }
}