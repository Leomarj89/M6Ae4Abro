package com.example.M6Ae4Abro.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class PrintBcryptOnce {
    @Bean
    CommandLineRunner printHashes(PasswordEncoder encoder) {
        return args -> {
            System.out.println("admin123 = " + encoder.encode("admin123"));
            System.out.println("Soporte#2025 = " + encoder.encode("Soporte#2025"));
            System.out.println("user123 = " + encoder.encode("user123"));
            System.out.println("Maria#2025 = " + encoder.encode("Maria#2025"));
            System.out.println("visitante123 = " + encoder.encode("visitante123"));
        };
    }
}
