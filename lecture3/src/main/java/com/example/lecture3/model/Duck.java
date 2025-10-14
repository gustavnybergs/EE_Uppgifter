package com.example.lecture3.model;

public class Duck {
    private String message;
    private String url;

    // konstruktorer
    public Duck() {
    }

    public Duck(String message, String url) {
        this.message = message;
        this.url = url;
    }

    // getters och setters
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}