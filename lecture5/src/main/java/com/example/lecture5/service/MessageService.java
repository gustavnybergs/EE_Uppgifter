package com.example.lecture5.service;

import com.example.lecture5.model.Message;
import com.example.lecture5.repository.MessageRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
public class MessageService {

    private static final Logger logger = LoggerFactory.getLogger(MessageService.class);

    private final MessageRepository messageRepository;

    @Autowired
    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    public Mono<Message> createMessage(Message message) {
        logger.info("Creating new message: {}", message.getMessage());

        // sätt dagens datum automatiskt (uppgift 5.75)
        message.setCreatedAt(LocalDateTime.now());

        // sätt default för pinned om inte satt
        if (message.getPinned() == null) {
            message.setPinned(false);
        }

        return messageRepository.save(message)
                .doOnSuccess(savedMessage ->
                        logger.info("Message created with ID: {}", savedMessage.getId())
                );
    }
}