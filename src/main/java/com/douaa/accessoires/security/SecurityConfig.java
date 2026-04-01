package com.douaa.accessoires.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests((requests) -> requests
                .requestMatchers("/webjars/**", "/css/**", "/js/**",
                                 "/accessDenied", "/login", "/").permitAll()
                .requestMatchers("/showCreate", "/saveAccessoire").hasAnyAuthority("ADMIN", "AGENT")
                .requestMatchers("/modifierAccessoire", "/supprimerAccessoire").hasAuthority("ADMIN")
                .requestMatchers("/ListeAccessoires").hasAnyAuthority("ADMIN", "AGENT", "USER")
                .anyRequest().authenticated())
                .formLogin(form -> form
                    .loginPage("/login")
                    .defaultSuccessUrl("/ListeAccessoires", true)
                    .permitAll())
                .logout(logout -> logout.permitAll())
                .httpBasic(Customizer.withDefaults())
                .exceptionHandling(exception -> exception.accessDeniedPage("/accessDenied"));

        return http.build();
    }
}