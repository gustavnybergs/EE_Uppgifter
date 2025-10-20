package com.example.lecture5.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table("messages")
public class Message {

    @Id
    private Long id;

    @NotBlank(message = "Message cannot be blank")
    @Size(min = 1, max = 255, message = "Message must be between 1 and 255 characters")
    @Column("message")
    private String message;

    @Column("created_at")
    private LocalDateTime createdAt;

    @Column("pinned")
    private Boolean pinned;

    // konstruktorer
    public Message() {
    }

    public Message(Long id, String message, LocalDateTime createdAt, Boolean pinned) {
        this.id = id;
        this.message = message;
        this.createdAt = createdAt;
        this.pinned = pinned;
    }

    // getters och setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Boolean getPinned() {
        return pinned;
    }

    public void setPinned(Boolean pinned) {
        this.pinned = pinned;
    }
}