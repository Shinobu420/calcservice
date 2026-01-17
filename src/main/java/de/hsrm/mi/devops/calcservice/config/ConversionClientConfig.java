package de.hsrm.mi.devops.calcservice.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.service.registry.ImportHttpServices;

import de.hsrm.mi.devops.calcservice.clients.ConversionClient;

@Configuration
@ImportHttpServices(ConversionClient.class)
public class ConversionClientConfig {

    @Bean
    RestClient conversionRestClient(
            @Value("${spring.cloud.http.services.conversionservice.url}") String baseUrl) {
        return RestClient.builder().baseUrl(baseUrl).build();
    }
}
