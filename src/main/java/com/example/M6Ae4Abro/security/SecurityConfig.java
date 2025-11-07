package com.example.M6Ae4Abro.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // Bean requerido por DaoAuthenticationProvider
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Autenticación usando tu UserDetailsService + BCrypt
    @Bean
    public DaoAuthenticationProvider daoAuthenticationProvider(
            UserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder
    ) {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder);
        return provider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            DaoAuthenticationProvider authProvider
    ) throws Exception {

        http
                .authenticationProvider(authProvider)

                .authorizeHttpRequests(auth -> auth
                        // estáticos y páginas públicas
                        .requestMatchers("/", "/login", "/error",
                                "/css/**", "/js/**", "/images/**").permitAll()

                        // SOLO ADMIN
                        .requestMatchers("/admin/**").hasRole("ADMIN")

                        // cualquier autenticado
                        .requestMatchers("/perfil/**", "/panel/**").authenticated()

                        // por defecto, bloquea cualquier otra ruta (ajústelo si lo necesita)
                        .anyRequest().denyAll()
                )

                // Form login personalizado
                .formLogin(form -> form
                        .loginPage("/login")                 // GET: muestra login.html
                        .loginProcessingUrl("/login")        // POST: procesa credenciales
                        .defaultSuccessUrl("/panel", true)   // éxito → panel general
                        .failureUrl("/login?error=true")
                        .permitAll()
                )

                // Logout
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout=true")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .permitAll()
                )

                // CSRF por defecto habilitado (buena práctica para formularios)
                .csrf(csrf -> { /* default */ });

        return http.build();
    }
}