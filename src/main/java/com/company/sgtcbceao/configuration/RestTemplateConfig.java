package com.company.sgtcbceao.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestTemplateConfig {

    private static final int TIMEOUT_CONNEXION_MS = 5_000;
    private static final int TIMEOUT_LECTURE_MS = 10_000;

    @Bean
    public RestTemplate restTemplate() {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(TIMEOUT_CONNEXION_MS);
        factory.setReadTimeout(TIMEOUT_LECTURE_MS);
        return new RestTemplate(factory);
    }
}