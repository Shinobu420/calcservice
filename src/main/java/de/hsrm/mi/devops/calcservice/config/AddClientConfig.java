package de.hsrm.mi.devops.calcservice.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

import de.hsrm.mi.devops.calcservice.clients.AddClient;

@Configuration
public class AddClientConfig {

    @Value("${spring.cloud.http.services.addservice.url}")
    String baseUrl;

    @Bean
    AddClient addRestClient() {
        RestClient restClient = RestClient.builder().baseUrl(baseUrl).build();
        return (x, y) -> {
            Integer result = restClient.get()
                    .uri(uriBuilder -> uriBuilder.path("/add").queryParam("x", x).queryParam("y", y).build())
                    .retrieve()
                    .body(Integer.class);
            return result != null ? result : 0;
        };
    }
}