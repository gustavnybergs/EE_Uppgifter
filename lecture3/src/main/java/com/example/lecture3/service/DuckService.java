package com.example.lecture3.service;

import com.example.lecture3.model.Duck;
import reactor.core.publisher.Mono;

public interface DuckService {
    Mono<Duck> getRandomDuck();
}