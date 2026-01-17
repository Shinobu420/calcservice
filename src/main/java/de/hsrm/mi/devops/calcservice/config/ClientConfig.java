package de.hsrm.mi.devops.calcservice.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.service.registry.ImportHttpServices;

import de.hsrm.mi.devops.calcservice.clients.AddClient;
import de.hsrm.mi.devops.calcservice.clients.ConversionClient;

@Configuration
public class ClientConfig {

    @Value("${spring.cloud.http.services.addservice.url}")
    private String addServiceUrl;

    @Value("${spring.cloud.http.services.conversionservice.url}")
    private String conversionServiceUrl;

    @Bean
    public AddClient addClient(RestClient.Builder builder) {
        RestClient restClient = builder.baseUrl(addServiceUrl).build();
        HttpServiceProxyFactory factory = HttpServiceProxyFactory
            .builderFor(RestClientAdapter.create(restClient)).build();
        return factory.createClient(AddClient.class);
    }

    @Bean
    public ConversionClient conversionClient(RestClient.Builder builder) {
        RestClient restClient = builder.baseUrl(conversionServiceUrl).build();
        HttpServiceProxyFactory factory = HttpServiceProxyFactory
            .builderFor(RestClientAdapter.create(restClient)).build();
        return factory.createClient(ConversionClient.class);
    }

    @Bean
    public RestClient.Builder restClientBuilder() {
        return RestClient.builder();
    }
}