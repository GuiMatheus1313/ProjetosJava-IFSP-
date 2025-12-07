package com.govarzea.sms.controller;


import com.govarzea.sms.service.FcmSender;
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
    private FcmSender smsService;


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
