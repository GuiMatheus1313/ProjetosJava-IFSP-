package com.govarzea.gestao_time.controller;

import com.govarzea.gestao_time.dto.MuralAvisoRequest;
import com.govarzea.gestao_time.model.MuralAviso;
import com.govarzea.gestao_time.service.FcmSender;
import com.govarzea.gestao_time.service.MuralAvisoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/mural")
@Tag(name = "Mural de Avisos", description = "Endpoints para gestão dos murais de avisos dos times")
public class MuralAvisoController {

    @Autowired
    private MuralAvisoService muralAvisoService;

    @Autowired
    private FcmSender smsService;

    @Operation(summary = "Buscar aviso por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Aviso encontrado"),
            @ApiResponse(responseCode = "404", description = "Aviso não encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<MuralAviso> findById(@PathVariable Long id) {
        MuralAviso mural = muralAvisoService.findById(id);
        return ResponseEntity.ok(mural);
    }

    @Operation(summary = "Listar todos os avisos do mural")
    @ApiResponse(responseCode = "200", description = "Lista de avisos")
    @GetMapping()
    public ResponseEntity<List<MuralAviso>> findAll() {
        List<MuralAviso> responseList = muralAvisoService.findAll();
        return ResponseEntity.ok(responseList);
    }

    @Operation(summary = "Criar novo aviso no mural")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Aviso criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Erro de validação"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @PostMapping()
    public ResponseEntity<MuralAviso> create(@RequestBody MuralAvisoRequest dto) {
        MuralAviso mural = muralAvisoService.insert(dto);
        return ResponseEntity.ok(mural);
    }



    @Operation(summary = "Atualizar aviso do mural")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Aviso atualizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Erro de validação"),
            @ApiResponse(responseCode = "404", description = "Aviso não encontrado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<MuralAviso> update(@PathVariable Long id, @RequestBody MuralAvisoRequest dto) {
        MuralAviso mural = muralAvisoService.update(id, dto);
        return ResponseEntity.ok(mural);
    }

    @Operation(summary = "Remover aviso do mural")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Aviso removido com sucesso"),
            @ApiResponse(responseCode = "404", description = "Aviso não encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        muralAvisoService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Teste SMS")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "SMS Feito"),
            @ApiResponse(responseCode = "404", description = "SMS não encontrado")
    })
    @GetMapping("/sms/token")
    public ResponseEntity<String> SmSTest(@RequestParam String token) {
        smsService.send(token, "Teste Titulo", "Teste corp");
        return ResponseEntity.ok("Testado com sucesso");
    }
}
