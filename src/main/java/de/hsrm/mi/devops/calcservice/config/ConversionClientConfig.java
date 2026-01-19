package de.hsrm.mi.devops.calcservice.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.web.client.RestClient;

import de.hsrm.mi.devops.calcservice.clients.ConversionClient;
import de.hsrm.mi.devops.calcservice.services.CalcException;

@Configuration
public class ConversionClientConfig {

    @Value("${spring.cloud.http.services.conversionservice.url}")
    String baseUrl;

    @Bean
    ConversionClient conversionRestClient() {
        RestClient restClient = RestClient.builder().baseUrl(baseUrl).build();
        return new ConversionClient() {
            @Retryable(
                retryFor = { CalcException.class },
                //muss mindestens 1 sein für den normalen call, 1 bdeutet 0 retries
                maxAttemptsExpression = "${conversionservice.retry+1:1}",
                backoff = @Backoff(delayExpression = "${conversionservice.delay:500}")
            )
            @Override
            public int fromRoman(String x) {
                Integer result = restClient.get()
                        .uri(uriBuilder -> uriBuilder.path("/fromRoman").queryParam("x", x).build())
                        .retrieve()
                        .body(Integer.class);
                return result != null ? result : 0;
            }
            
            @Retryable(
                retryFor = { CalcException.class },
                //muss mindestens 1 sein für den normalen call, 1 bdeutet 0 retries
                maxAttemptsExpression = "${conversionservice.retry+1:1}",
                backoff = @Backoff(delayExpression = "${conversionservice.delay:500}")
            )
            @Override
            public String toRoman(int x) {
                return restClient.get()
                        .uri(uriBuilder -> uriBuilder.path("/toRoman").queryParam("x", x).build())
                        .retrieve()
                        .body(String.class);
            }
        };
    }
}