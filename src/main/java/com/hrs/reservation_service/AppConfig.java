package com.hrs.reservation_service;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class AppConfig {

    @Bean
    @Scope("prototype")
    public WebClient reserveHotelWebClient(WebClient.Builder webClientBuilder)
    {
//        List<ServiceInstance> instances = discoveryClient.getInstances("auth-service");
//        //No load balancing algorithm is used here, so we are just taking the first instance
//        // you can use load balancing algorithm like round robin or random if you want
//        String hostname = instances.get(0).getHost();
//        String port = String.valueOf(instances.get(0).getPort());

        return webClientBuilder
                .baseUrl(String.format("http://%s:%s/api/v1/hotel/internal", "localhost", "8081"))
                .filter(new LoggingWebClientFilter())
                .build();
    }
}
