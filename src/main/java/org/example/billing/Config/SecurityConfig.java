package org.example.billing.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean
    SecurityFilterChain security(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())                 // на время разработки
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll()                   // РАЗРЕШИТЬ всё
                )
                .headers(h -> h.frameOptions(f -> f.sameOrigin())); // нужно, если используете H2 console
        return http.build();
    }
}
