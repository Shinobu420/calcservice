package de.hsrm.mi.devops.calcservice.config;

import de.hsrm.mi.devops.calcservice.clients.AddClient;
import de.hsrm.mi.devops.calcservice.clients.ConversionClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class ClientConfig {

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
}