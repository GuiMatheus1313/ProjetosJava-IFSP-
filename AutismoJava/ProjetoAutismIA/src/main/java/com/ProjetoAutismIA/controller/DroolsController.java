package com.ProjetoAutismIA.controller;

import com.ProjetoAutismIA.busiObject.Rate;
import com.ProjetoAutismIA.fact.Participant;
import com.ProjetoAutismIA.service.DroolsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bankservice")
@Tag(name="Serviço de Limite de crédito", description = "Operações CRUD para Evento")
public class DroolsController {
    @Autowired
    private DroolsService bankService;

    @Operation(
            summary = "Obtém taxa para o participante",
            description = "Recebe um participante e retorna a taxa calculada pelas regras do Drools."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Taxa calculada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @PostMapping("/getrate")
    public ResponseEntity<Rate> getRate(@RequestBody Participant request){
        Rate rate = bankService.getRate(request);
        return new ResponseEntity<>(rate, HttpStatus.OK);
    }
}
