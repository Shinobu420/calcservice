package de.hsrm.mi.devops.calcservice.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.registry.ImportHttpServices;

import de.hsrm.mi.devops.calcservice.clients.AddClient;
import de.hsrm.mi.devops.calcservice.clients.ConversionClient;

@Configuration
@ImportHttpServices(value = AddClient.class, group = "addservice")
@ImportHttpServices(value = ConversionClient.class, group = "conversionservice")
public class ClientConfig {
/* 
    @Bean
    public AddClient addClient(@Value("${addservice.url}") String url) {
        // Fix: Manually create the builder instead of injecting it
        RestClient client = RestClient.builder()
                .baseUrl(url)
                .build();

        RestClientAdapter adapter = RestClientAdapter.create(client);
        return HttpServiceProxyFactory.builderFor(adapter)
                .build()
                .createClient(AddClient.class);
    }

    @Bean
    public ConversionClient conversionClient(@Value("${conversionservice.url}") String url) {
        // Fix: Manually create the builder instead of injecting it
        RestClient client = RestClient.builder()
                .baseUrl(url)
                .build();

        RestClientAdapter adapter = RestClientAdapter.create(client);
        return HttpServiceProxyFactory.builderFor(adapter)
                .build()
                .createClient(ConversionClient.class);
    }
                */
}