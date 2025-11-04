package com.inturn.inturn_app.config;

import com.inturn.inturn_app.security.JwtAuthenticationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.http.HttpMethod;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final UserDetailsService userDetailsService;
    private final PasswordEncoder passwordEncoder;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(AbstractHttpConfigurer::disable)
            .authorizeHttpRequests(auth -> auth

                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/students").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/companies").permitAll()

                .requestMatchers(HttpMethod.GET, "/api/students/**").hasAnyRole("STUDENT", "COMPANY")
                .requestMatchers(HttpMethod.GET, "/api/companies/**").hasAnyRole("STUDENT", "COMPANY")

                .requestMatchers(HttpMethod.PUT, "/api/students/**").hasRole("STUDENT")
                .requestMatchers(HttpMethod.DELETE, "/api/students/**").hasRole("STUDENT")
                .requestMatchers(HttpMethod.PUT, "/api/companies/**").hasRole("COMPANY")
                .requestMatchers(HttpMethod.DELETE, "/api/companies/**").hasRole("COMPANY")

                .requestMatchers(HttpMethod.GET, "/api/internships/**").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/internships/**").hasRole("COMPANY")
                .requestMatchers(HttpMethod.PUT, "/api/internships/**").hasRole("COMPANY")
                .requestMatchers(HttpMethod.DELETE, "/api/internships/**").hasRole("COMPANY")

                .requestMatchers("/api/**").hasAnyRole("STUDENT", "COMPANY")
                .anyRequest().authenticated()
            )
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            .authenticationProvider(authenticationProvider())
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder);
        return authProvider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
