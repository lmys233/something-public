package com.learn.fivedatawrittenexam.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean
    public UserDetailsService userDetailsService(){
        UserDetails test = User
                .withUsername("test")
                .password(passwordEncoder().encode("123456"))
                .roles("test")
                .build();

        return new InMemoryUserDetailsManager(test);
    }
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{
        httpSecurity
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/login").permitAll()  //允许访问登录接口
                        .requestMatchers("/hello_world").authenticated()  //登录了才能访问hello
                ).formLogin(form -> form
                        .loginProcessingUrl("/login")
                        .defaultSuccessUrl("/hello_world", true)
                        .failureUrl("/login")
                )
                .csrf(csrf -> csrf.disable());

        return httpSecurity.build();
    }
}
