package com.example.sales;

import com.example.sales.services.CurrencyExceptionMapper;
import com.example.sales.services.CurrencyServiceImpl;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.jersey.ResourceConfigCustomizer;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

/** Everything the currency module needs from the host application. */
@Configuration
public class CurrencyModuleConfig {

    @Bean
    ResourceConfigCustomizer currencyResources() {
        return config -> {
            config.register(CurrencyServiceImpl.class);
            config.register(CurrencyExceptionMapper.class);
        };
    }

    /** CORS for the currency paths only. */
    @Bean
    FilterRegistrationBean<CorsFilter> currencyCorsFilter(
            @Value("${currency.cors.allowed-origins:http://127.0.0.1:8091,http://localhost:8091,http://127.0.0.1:8092,http://localhost:8092,http://localhost:5173,http://127.0.0.1:5173}")
            List<String> origins) {
        CorsConfiguration cors = new CorsConfiguration();
        cors.setAllowedOrigins(origins);
        cors.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        cors.setAllowedHeaders(List.of("Content-Type", "Accept"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/api/currencies", cors);
        source.registerCorsConfiguration("/api/currencies/**", cors);

        FilterRegistrationBean<CorsFilter> registration = new FilterRegistrationBean<>(new CorsFilter(source));
        registration.setName("currencyCorsFilter");
        registration.addUrlPatterns("/api/currencies", "/api/currencies/*");
        registration.setOrder(Ordered.HIGHEST_PRECEDENCE);
        return registration;
    }
}
