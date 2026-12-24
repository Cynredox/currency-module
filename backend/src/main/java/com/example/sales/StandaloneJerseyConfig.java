package com.example.sales;

import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.servlet.ServletProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Standalone only: the host application keeps its own ResourceConfig if it has one. */
@Configuration
public class StandaloneJerseyConfig {

    @Bean
    ResourceConfig resourceConfig() {
        ResourceConfig config = new ResourceConfig();
        // In filter mode, unknown paths fall through to static files and Spring MVC.
        config.property(ServletProperties.FILTER_FORWARD_ON_404, true);
        return config;
    }
}
