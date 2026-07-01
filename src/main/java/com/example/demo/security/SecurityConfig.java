package com.example.demo.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

@Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

    http
        .csrf(csrf -> csrf.disable())

     .authorizeHttpRequests(auth -> auth
    .requestMatchers(
        "/home",
        "/register",
        "/iniciarSesion",
        "/ropa",
        "/accesorios",
        "/promociones",
        "/ofertas",
        "/reservas/**",
        "/img/**",
        "/css/**",
        "/js/**"
    ).permitAll()

            .requestMatchers("/olvido-password/**").permitAll()
            .requestMatchers("/restablecer-password/**").permitAll()
    .requestMatchers("/admin/**").hasRole("ADMIN")
    .requestMatchers("/carrito/**", "/checkout", "/bizum-instrucciones/**").hasRole("USER")
    .requestMatchers("/reservas/**").hasRole("USER")
    .requestMatchers("/mis-reservas").hasRole("USER")
    .anyRequest().authenticated()
)

        .formLogin(login -> login
            .loginPage("/iniciarSesion")
            .loginProcessingUrl("/iniciarSesion")
            .defaultSuccessUrl("/home", true)
            .failureUrl("/iniciarSesion?error=true")
            .permitAll()
        )

        .logout(logout -> logout
            .logoutUrl("/logout")
            .logoutSuccessUrl("/home")
            .permitAll()
        );

    return http.build();
}


}
