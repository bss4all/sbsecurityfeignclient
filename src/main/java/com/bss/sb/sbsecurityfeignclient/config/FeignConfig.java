package com.bss.sb.sbsecurityfeignclient.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import feign.RequestInterceptor;
import feign.RequestTemplate;

@Configuration
public class FeignConfig {
	@Bean
    public RequestInterceptor requestInterceptor() {
        return new RequestInterceptor() {
            @Override
            public void apply(RequestTemplate template) {
                // Example: Add Authorization header
                template.header("Authorization", "Bearer my-static-token");

                // Example: Add custom header
                template.header("X-Correlation-Id", java.util.UUID.randomUUID().toString());
            }
        };
    }

}
