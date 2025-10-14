package com.example.lecture3.controller;

import com.example.lecture3.model.Duck;
import com.example.lecture3.service.DuckService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class DuckController {

    private final DuckService duckService;

    @Autowired
    public DuckController(DuckService duckService) {
        this.duckService = duckService;
    }

    @GetMapping("/duck")
    public Mono<ResponseEntity<Duck>> getRandomDuck() {
        return duckService.getRandomDuck()
                .map(duck -> ResponseEntity.ok(duck))
                .switchIfEmpty(Mono.just(ResponseEntity.notFound().build()));
    }
}