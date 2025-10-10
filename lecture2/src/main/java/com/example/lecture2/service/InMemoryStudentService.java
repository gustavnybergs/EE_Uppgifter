package com.example.lecture2.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("dev")  // nytt
@Service
public class InMemoryStudentService implements StudentService {

    @Override
    public String getStudentInfo(Long id) {
        return "Hello from InMemory (id = " + id + ")";
    }
}