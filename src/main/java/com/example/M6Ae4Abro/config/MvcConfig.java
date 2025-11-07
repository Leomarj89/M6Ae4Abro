package com.example.M6Ae4Abro.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class MvcConfig implements WebMvcConfigurer {

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // Raíz -> login (puedes cambiar a /panel si quieres)
        registry.addRedirectViewController("/", "/login");

        // Mapeos directos a templates Thymeleaf
        registry.addViewController("/login").setViewName("login");
        registry.addViewController("/panel").setViewName("panel");
        registry.addViewController("/perfil").setViewName("perfil");
        registry.addViewController("/admin").setViewName("admin");
    }
}