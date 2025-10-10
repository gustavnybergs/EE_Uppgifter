package com.example.lecture2.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("prod")  // nytt
@Service
public class JpaStudentService implements StudentService {

    @Override
    public String getStudentInfo(Long id) {
        return "Hello from JPA (id = " + id + ")";
    }
}
/*
Uppgift #6 - Svar:
Vilken service kördes? JpaStudentService
Varför? Både services har @Service, men JpaStudentService har
@Primary som säger åt Spring att använda denna som standard när det
finns flera beans av samma typ!
*/

