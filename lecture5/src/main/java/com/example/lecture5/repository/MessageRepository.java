package com.example.lecture5.repository;

import com.example.lecture5.model.Message;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MessageRepository extends ReactiveCrudRepository<Message, Long> {
    // reaktiv repository som returnerar Mono/Flux
}