package com.example.academia.config;

import org.h2.server.web.JakartaWebServlet;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class H2ConsoleConfig {

    @Bean
    public ServletRegistrationBean<JakartaWebServlet> h2ConsoleServlet() {
        ServletRegistrationBean<JakartaWebServlet> registro =
                new ServletRegistrationBean<>(new JakartaWebServlet(), "/h2-console/*");

        registro.addInitParameter("webAllowOthers", "false");

        return registro;
    }
}