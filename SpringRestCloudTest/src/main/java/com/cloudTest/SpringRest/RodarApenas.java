package com.cloudTest.SpringRest;

import com.cloudTest.SpringRest.Services.Contact;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RodarApenas implements CommandLineRunner {

    @Autowired
    private Contact repository;
    @Override
    public void run(String... args) throws Exception {
        System.out.println("Oi eu estou rodando sozinho");
        repository.getCreated();
    }
}
