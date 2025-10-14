package com.example.lecture3.service;

import com.example.lecture3.model.Duck;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class DefaultDuckService implements DuckService {

    private final WebClient webClient;

    @Autowired
    public DefaultDuckService(WebClient webClient) {
        this.webClient = webClient;
    }

    @Override
    public Mono<Duck> getRandomDuck() {
        return webClient.get()
                .uri("/random")  // baseUrl är redan satt till https://random-d.uk/api/v2
                .retrieve()
                .onStatus(
                        httpStatus -> httpStatus.is4xxClientError(),
                        clientResponse -> Mono.error(new RuntimeException("Client Error"))
                )
                .onStatus(
                        httpStatus -> httpStatus.is5xxServerError(),
                        clientResponse -> Mono.error(new RuntimeException("Server Error"))
                )
                .bodyToMono(Duck.class);
    }
}