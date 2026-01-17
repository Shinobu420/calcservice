package de.hsrm.mi.devops.calcservice.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.service.registry.ImportHttpServices;

import de.hsrm.mi.devops.calcservice.clients.AddClient;

@Configuration
@ImportHttpServices(AddClient.class)
public class AddClientConfig {

    @Bean
    RestClient addRestClient(
            @Value("${spring.cloud.http.services.addservice.url}") String baseUrl) {
        return RestClient.builder().baseUrl(baseUrl).build();
    }
}
