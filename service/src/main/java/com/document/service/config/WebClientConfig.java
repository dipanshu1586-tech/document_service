package com.document.service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {


    @Bean
    public WebClient workflowWebClient(WebClient.Builder builder,
                                       @Value("${workflow-api.base-url}") String workflowBaseUrl) {
        return builder
                .baseUrl(workflowBaseUrl + "/api/v1/workflow")
                .build();
    }
}
