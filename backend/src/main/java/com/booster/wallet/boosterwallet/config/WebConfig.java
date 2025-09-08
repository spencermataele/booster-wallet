package com.booster.wallet.boosterwallet.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // Forward anything that isn't /api or a file with an extension
        registry.addViewController("/{spring:(?!api|actuator|static|assets|favicon\\.ico).*$}")
                .setViewName("forward:/index.html");
        registry.addViewController("/**/{spring:(?!api|actuator|static|assets).*$}")
                .setViewName("forward:/index.html");
    }
}