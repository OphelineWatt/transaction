package com.cda.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.cda.security.JwtFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
public SecurityFilterChain filterChain(HttpSecurity http, JwtFilter jwtFilter) throws Exception {
    // http
    //     .csrf(csrf -> csrf.disable())
    //     .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // Pas de session côté serveur
    //     .authorizeHttpRequests(auth -> auth
    //         .requestMatchers("/auth/**").permitAll() // Tout le monde peut tenter de se connecter
    //         .requestMatchers(HttpMethod.POST, "/users").hasAuthority("ADMIN") // Seul l'ADMIN crée
    //         .requestMatchers(HttpMethod.PATCH, "/users/*/disable").hasAnyAuthority("ADMIN", "MANAGER") // Admin ou Manager
    //         .anyRequest().authenticated() // Le reste demande juste d'être connecté
    //     );

    // // On ajoute notre filtre JWT avant le filtre d'authentification standard
    // http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
    
    // return http.build();
      http.csrf(csrf -> csrf.disable())
        .authorizeHttpRequests(auth -> 
            auth.anyRequest().permitAll()
        );
        return http.build();
    }
}
