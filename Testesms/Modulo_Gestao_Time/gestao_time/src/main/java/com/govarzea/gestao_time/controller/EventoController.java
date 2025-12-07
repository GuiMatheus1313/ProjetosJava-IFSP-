package com.govarzea.gestao_time.controller;

import com.govarzea.gestao_time.dto.EventoRequest;
import com.govarzea.gestao_time.model.Evento;
import com.govarzea.gestao_time.service.EventoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/evento")
@Tag(name = "Evento", description = "Operações CRUD para Evento")
public class EventoController {
    @Autowired
    private EventoService eventoService;

    @Operation(summary = "Cria um novo evento")
    @PostMapping
    public Evento create(@RequestBody EventoRequest dto) {
        return eventoService.insert(dto);
    }

    @Operation(summary = "Lista todos os eventos")
    @GetMapping
    public List<Evento> findAll() {
        return eventoService.findAll();
    }

    @Operation(summary = "Busca um evento pelo ID")
    @GetMapping("/{id}")
    public Evento findById(@PathVariable Long id) {
        return eventoService.findById(id);
    }

    @Operation(summary = "Atualiza um evento existente")
    @PutMapping("/{id}")
    public Evento update(@PathVariable Long id, @RequestBody EventoRequest dto) {
        return eventoService.update(id, dto);
    }

    @Operation(summary = "Deleta um evento pelo ID")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        eventoService.delete(id);
    }
}
