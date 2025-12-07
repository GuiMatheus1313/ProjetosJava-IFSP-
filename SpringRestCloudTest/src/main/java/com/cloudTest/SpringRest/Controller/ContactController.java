package com.cloudTest.SpringRest.Controller;

import com.cloudTest.SpringRest.Model.Contact;
import com.cloudTest.SpringRest.Repository.ContactRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contacts")
public class ContactController {

    @Autowired
    private ContactRepository repo;

    // Dados iniciais no banco (Hibernate/H2)
    @PostConstruct
    public void init() {
        repo.save(new Contact("João da Silva", "joao@gmail.com", "11999999999"));
        repo.save(new Contact("Maria Oliveira", "maria@gmail.com", "21988888888"));
        repo.save(new Contact("Carlos Souza", "carlos@gmail.com", "31977777777"));
    }

    @GetMapping("/all")
    public List<Contact> findAll(){
        System.out.println("OI ESTOU EXECUTANDO TODOS");
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Contact> findById(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Contact create(@RequestBody Contact contact) {
        return repo.save(contact);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Contact> update(@PathVariable Long id, @RequestBody Contact newData) {
        return repo.findById(id)
                .map(existing -> {
                    existing.setName(newData.getName());
                    existing.setEmail(newData.getEmail());
                    existing.setPhone(newData.getPhone());
                    return ResponseEntity.ok(repo.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
/*
    @GetMapping("/{id}")
    public ResponseEntity<Contact> findById(@PathVariable Long id){
        return ResponseEntity.ok().body(repo.findById(id).get());
    }
    */

}
