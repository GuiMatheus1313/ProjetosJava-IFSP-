package com.govarzeasocial.social.controller;

import com.govarzeasocial.social.model.Dirigente;
import com.govarzeasocial.social.model.Jogador;
import com.govarzeasocial.social.service.DirigenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/dirigente")
public class DirigenteController {
    @Autowired
    private DirigenteService dirigenteService;

    @PreAuthorize("hasRole('DIRIGENTE')")
    @GetMapping
    public ResponseEntity<List<Dirigente>> findAll() {
        return ResponseEntity.ok(dirigenteService.findAll());
    }

    @PreAuthorize("hasAuthority('DIRIGENTE')")
    @GetMapping("/{cpf}")
    public ResponseEntity<Dirigente> findById(@PathVariable String cpf) {
        return ResponseEntity.ok(dirigenteService.findById(cpf));
    }

    @PostMapping
    public ResponseEntity<Dirigente> insert(@RequestBody Dirigente dirigente) {
        return ResponseEntity.ok(dirigenteService.insert(dirigente));
    }
}
