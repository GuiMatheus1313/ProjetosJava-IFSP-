package com.cloudTest.SpringRest.Services;

import com.cloudTest.SpringRest.Repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.LongStream;

@Service
public class Contact {

    @Autowired
    private ContactRepository repo;

    public void getCreated(){
        repo.deleteAll();
        LongStream.range(1, 11)
                .mapToObj(i -> new com.cloudTest.SpringRest.Model.Contact("Contact " + i, "contact" + i + "@email.com", "(111) 111-1111"))
                .map(v -> repo.save(v))
                .forEach(System.out::println);
    }

    public List<com.cloudTest.SpringRest.Model.Contact> getAll(){
        return repo.findAll();
    }
}
