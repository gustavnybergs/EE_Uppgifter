package com.example.lecture2.model;

public class Student {
    private Long id;
    private String name;

    // konstruktor
    public Student(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    // getters och setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}