package com.example.bucketTest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/v1/time")
@Tag(name = "Time", description = "Endpoints de Time")
public class TimeController {
    @Autowired
    private TimeService fileUploadService;

    @Operation(summary = "Time aaacriar")
    @PostMapping
    public Time criar(@RequestBody Time time) {
        return fileUploadService.save(time);
    }

    @Operation(summary = "Cadastrar UM TIME ICONE", description = "Cadastrar ICONE TIME")
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Sucesso em Cadastrar"),
                    @ApiResponse(responseCode = "500", description = "Erro no servidor interno", content = @Content)
            }
    )
    @PostMapping("/{id}/upload")
    public ResponseEntity<Object> uploadFile(@PathVariable Long id, @RequestParam("file") MultipartFile file){

        try {
            fileUploadService.uploadBancoTIME(id,file);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    @Operation(summary = "Pegar foto time icone")
    @GetMapping("/{id}/foto/url")
    public ResponseEntity<String> getFotoUrl(@PathVariable Long id) throws IOException {
        String url = fileUploadService.gerarUrlFoto(id);
        return ResponseEntity.ok(url);
    }
}
