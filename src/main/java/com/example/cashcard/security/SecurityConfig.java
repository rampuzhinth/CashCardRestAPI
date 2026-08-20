package com.example.cashcard.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;

import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/h2-console/**")
                .permitAll()

                .anyRequest()
                .authenticated()
            )

            .headers(headers ->
                headers.frameOptions(
                    frame -> frame.sameOrigin()
                )
            )

            .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    public UserDetailsManager userDetailsManager() {

        UserDetails user =
                User.withUsername("ram")
                    .password("{noop}password")
                    .roles("USER")
                    .build();

        return new InMemoryUserDetailsManager(user);
    }
}