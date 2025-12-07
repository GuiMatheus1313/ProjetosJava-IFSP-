package com.example.bucketTest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/v1/pessoa")
@Tag(name = "Pessoa", description = "Endpoints de Pessoa")
public class PessoaController {

    @Autowired
    private PessoaService fileUploadService;


    @Operation(summary = "Cadastrar UMA Pessoa", description = "Cadastrar UMA da tabela Pessoa")
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Sucesso em Cadastrar"),
                    @ApiResponse(responseCode = "500", description = "Erro no servidor interno", content = @Content)
            }
    )
    @PostMapping("/{id}/upload")
    public ResponseEntity<Object> uploadFile(@PathVariable String id, @RequestParam("file") MultipartFile file){

        try {
            fileUploadService.uploadBanco(id,file);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping
    public List<Pessoa> listar() {
        return fileUploadService.findAll();
    }

    @GetMapping("/{id}")
    public Pessoa buscarPorId(@PathVariable Long id) {
        return fileUploadService.findById(id);
    }

    @PostMapping
    public Pessoa criar(@RequestBody Pessoa pessoa) {
        return fileUploadService.save(pessoa);
    }

    @PutMapping("/{id}")
    public Pessoa atualizar(@PathVariable Long id, @RequestBody Pessoa pessoa) {
        return fileUploadService.update(id, pessoa);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        fileUploadService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/foto/url")
    public ResponseEntity<String> getFotoUrl(@PathVariable String id) throws IOException {
        String url = fileUploadService.gerarUrlFoto(id);
        return ResponseEntity.ok(url);
    }


}
