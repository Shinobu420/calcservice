package de.hsrm.mi.devops.calcservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.service.registry.ImportHttpServices;

import de.hsrm.mi.devops.calcservice.clients.AddClient;
import de.hsrm.mi.devops.calcservice.clients.ConversionClient;

@Configuration
@ImportHttpServices(value = AddClient.class, group = "addservice")
@ImportHttpServices(value = ConversionClient.class, group = "conversionservice")
public class ClientConfig {
        @Bean
    public RestClient.Builder restClientBuilder() {
        return RestClient.builder();
    }
}