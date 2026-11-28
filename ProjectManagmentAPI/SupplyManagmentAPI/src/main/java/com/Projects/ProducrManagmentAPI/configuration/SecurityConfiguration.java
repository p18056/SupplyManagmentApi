package com.Projects.ProducrManagmentAPI.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration 
@EnableWebSecurity
public class SecurityConfiguration {

    public SecurityConfiguration()
    {

    }  
    @Bean 
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception
    {
        http.csrf(customizer -> customizer.disable())
        .authorizeHttpRequests(requests -> requests
        .requestMatchers("/auth/**").permitAll()
        .requestMatchers("/users/**").hasRole("Admin")
        .requestMatchers("/products/**").hasRole("Admin")
        .requestMatchers("/orders/**").hasAnyRole("User","Admin")
        .anyRequest()
        .authenticated());

    
        http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        return http.build();
    }
    
}
