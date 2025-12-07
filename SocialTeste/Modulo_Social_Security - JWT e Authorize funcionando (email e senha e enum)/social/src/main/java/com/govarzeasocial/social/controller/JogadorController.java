package com.govarzeasocial.social.controller;

import com.govarzeasocial.social.model.Jogador;
import com.govarzeasocial.social.service.JogadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/jogador")
public class JogadorController {

    @Autowired
    private JogadorService jogadorService;

    @PreAuthorize("hasRole('JOGADOR')")
    @GetMapping
    public ResponseEntity<List<Jogador>> findAll() {
        return ResponseEntity.ok(jogadorService.findAll());
    }

    @PreAuthorize("hasAuthority('JOGADOR')")
    @GetMapping("/{cpf}")
    public ResponseEntity<Jogador> findById(@PathVariable String cpf) {
        return ResponseEntity.ok(jogadorService.findById(cpf));
    }

    @PostMapping
    public ResponseEntity<Jogador> insert(@RequestBody Jogador jogador) {
        return ResponseEntity.ok(jogadorService.insert(jogador));
    }


}
