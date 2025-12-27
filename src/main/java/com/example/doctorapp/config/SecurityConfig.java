package com.example.doctorapp.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // admin creds from application.properties
    @Value("${admin.username:admin}")
    private String adminUsername;

    @Value("${admin.password:admin123}")
    private String adminPassword;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // CSRF disabled => no _csrf token in Thymeleaf.
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth
                        // Public pages
                        .requestMatchers("/", "/home", "/about", "/contact",
                                "/css/**", "/js/**", "/images/**").permitAll()

                        // Admin area (for now: any logged-in user, so you can test UI)
                        .requestMatchers("/admin/**").authenticated()

                        // User dashboard, appointments and chatbot require login
                        .requestMatchers("/user/**", "/appointments/**", "/chat").authenticated()

                        // Everything else also requires login
                        .anyRequest().authenticated()
                )

                // Google OAuth2 login for normal users
                .oauth2Login(oauth -> oauth
                        .defaultSuccessUrl("/user/dashboard", true)
                )

                // HTTP Basic for hitting admin endpoints with the in-memory admin if you want
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        // In-memory admin. Credentials from application.properties.
        UserDetails admin = User.withUsername(adminUsername)
                .password("{noop}" + adminPassword) // {noop} = plain text password encoder
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(admin);
    }
}
