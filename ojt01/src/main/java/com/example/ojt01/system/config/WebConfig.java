package com.example.ojt01.system.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Map /upload/studentImage/** → uploads/studentImage/ (local folder)
        registry.addResourceHandler("/upload/studentImage/**")
                .addResourceLocations("file:uploads/studentImage/");
    }
}
