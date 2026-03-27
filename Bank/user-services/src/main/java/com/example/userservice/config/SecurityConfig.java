//package com.example.userservice.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//
//import org.springframework.security.web.SecurityFilterChain;
//
//@Configuration
//public class SecurityConfig {
//
//    @Bean
//    public BCryptPasswordEncoder passwordEncoder(){
//
//        return new BCryptPasswordEncoder();
//
//    }
//
//    @Bean
//    public SecurityFilterChain filterChain(
//            HttpSecurity http)
//            throws Exception {
//
//        http
//                .csrf(csrf -> csrf.disable())
//
//                .authorizeHttpRequests(auth -> auth
//
//                        .requestMatchers(
//                                "/login",
//                                "/signup",
//                                "/doLogin",
//                                "/doSignup"
//                        ).permitAll()
//
//                        .anyRequest().authenticated()
//
//                )
//
//                .logout(logout -> logout
//
//                        .logoutUrl("/logout")
//
//                        .logoutSuccessUrl("/login")
//
//                        .invalidateHttpSession(true)
//
//                );
//
//        return http.build();
//
//    }
//}
//package com.example.userservice.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//
//import org.springframework.security.web.SecurityFilterChain;
//
//@Configuration
//public class SecurityConfig {
//
//    @Bean
//    public BCryptPasswordEncoder passwordEncoder(){
//
//        return new BCryptPasswordEncoder();
//
//    }
//
//    @Bean
//    public SecurityFilterChain filterChain(
//            HttpSecurity http)
//            throws Exception {
//
//        http
//                .csrf(csrf -> csrf.disable())
//
//                .authorizeHttpRequests(auth -> auth
//
//                        .requestMatchers(
//                                "/login",
//                                "/signup",
//                                "/doLogin",
//                                "/doSignup",
//                                "/h2-console/**"
//                        ).permitAll()
//
//                        .anyRequest().authenticated()
//
//                )
//
//                .headers(headers ->
//                        headers.frameOptions(frame ->
//                                frame.disable())
//                )
//
//                .logout(logout -> logout
//
//                        .logoutUrl("/logout")
//
//                        .logoutSuccessUrl("/login")
//
//                        .invalidateHttpSession(true)
//
//                );
//
//        return http.build();
//
//    }
//}
//package com.example.userservice.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//
//import org.springframework.security.web.SecurityFilterChain;
//
//@Configuration
//public class SecurityConfig {
//
//    @Bean
//    public BCryptPasswordEncoder passwordEncoder(){
//
//        return new BCryptPasswordEncoder();
//
//    }
//
//    @Bean
//    public SecurityFilterChain filterChain(
//            HttpSecurity http)
//            throws Exception {
//
//        http
//
//                // Disable CSRF (important for Postman)
//                .csrf(csrf -> csrf.disable())
//
//                // Allow public URLs
//                .authorizeHttpRequests(auth -> auth
//
//                        .requestMatchers(
//                                "/login",
//                                "/signup",
//                                "/doLogin",
//                                "/doSignup",
//                                "/h2-console/**"
//                        ).permitAll()
//
//                        .anyRequest().authenticated()
//
//                )
//
//                // Allow H2 console
//                .headers(headers ->
//                        headers.frameOptions(frame ->
//                                frame.disable())
//                )
//
//                // Disable default login page
//                .formLogin(form -> form.disable())
//
//                .logout(logout -> logout
//
//                        .logoutUrl("/logout")
//
//                        .logoutSuccessUrl("/login")
//
//                        .invalidateHttpSession(true)
//
//                );
//
//        return http.build();
//
//    }
//}
//package com.example.userservice.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//
//import org.springframework.security.web.SecurityFilterChain;
//
//@Configuration
//public class SecurityConfig {
//
//    @Bean
//    public BCryptPasswordEncoder passwordEncoder(){
//        return new BCryptPasswordEncoder();
//    }
//
//    @Bean
//    public SecurityFilterChain filterChain(
//            HttpSecurity http)
//            throws Exception {
//
//        http
//
//                // Disable CSRF
//                .csrf(csrf -> csrf.disable())
//
//                // Allow public URLs
//                .authorizeHttpRequests(auth -> auth
//
//                        .requestMatchers(
//                                "/login",
//                                "/signup",
//                                "/doLogin",
//                                "/doSignup",
//                                "/h2-console/**"
//                        ).permitAll()
//
//                        .anyRequest().authenticated()
//
//                )
//
//                // Enable form login
//                .formLogin(form -> form
//
//                        .loginPage("/login")
//                        .defaultSuccessUrl("/dashboard", true)
//                        .permitAll()
//                )
//
//                // Logout config
//                .logout(logout -> logout
//
//                        .logoutUrl("/logout")
//                        .logoutSuccessUrl("/login")
//                        .invalidateHttpSession(true)
//                )
//
//                // Allow H2 console
//                .headers(headers ->
//                        headers.frameOptions(frame ->
//                                frame.disable())
//                );
//
//        return http.build();
//    }
//}

package com.example.userservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public BCryptPasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(
            HttpSecurity http)
            throws Exception {

        http

                // Disable CSRF
                .csrf(csrf -> csrf.disable())

                // Allow all URLs (we handle login manually)
                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(
                                "/login",
                                "/signup",
                                "/doLogin",
                                "/doSignup",
                                "/dashboard",
                                "/account/**",
                                "/card/**",
                                "/h2-console/**"
                        ).permitAll()

                        .anyRequest().permitAll()

                )

                // Disable Spring login system
                .formLogin(form -> form.disable())

                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login")
                        .invalidateHttpSession(true)
                        .clearAuthentication(true)
                        .permitAll()
                )

                // Allow H2 console
                .headers(headers ->
                        headers.frameOptions(frame ->
                                frame.disable())
                );

        return http.build();

    }
}