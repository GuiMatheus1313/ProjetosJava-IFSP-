package com.example.testeApiDAMS;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/product")
@Tag(name = "Produtos", description = "Endpoints relacionados à manipulação de produtos")
public class Controller {

    @Autowired
    private Service service;

    List<Product> products = new ArrayList<>();
    @PostConstruct
    void testeObjetos(){


        products.add(new Product(1L, "Notebook", "Notebook potente", 3999.99, "https://exemplo.com/notebook.png"));
        products.add(new Product(2L, "Mouse", "Mouse sem fio", 99.90, "https://exemplo.com/mouse.png"));
        products.add(new Product(3L, "Teclado", "Teclado mecânico", 199.90, "https://exemplo.com/teclado.png"));

        // Exibir os produtos
        for (Product p : products) {
            System.out.println(p);
        }
    }

    @GetMapping("/hello")
    public String helloWorld(){
        return service.welcome();
    }

    @Operation(summary = "Pega todos os produtos", description = "Endpoint que retorna todos os produtos")
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Sucesso"),
                    @ApiResponse(responseCode = "500", description = "Erro interno")
            }
    )
    @GetMapping("/all")
    ResponseEntity<List<Product>> allProducts(){
        System.out.println("Eu peguei todos os produtos");
        return ResponseEntity.ok().body(products);
    }

    @Operation(summary = "Pega UM produto", description = "Endpoint que retorna UM produto")
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Sucesso"),
                    @ApiResponse(responseCode = "500", description = "Erro interno")
            }
    )
    @GetMapping("/{id}")
    ResponseEntity<Product> oneProduct(@PathVariable Integer id){
        System.out.println("Eu peguei UM PRODUTO");
        return ResponseEntity.ok().body(products.get(id));
    }

    @Operation(summary = "Cria um produto", description = "Endpoint que faz criar um produto")
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Sucesso"),
                    @ApiResponse(responseCode = "500", description = "Erro interno")
            }
    )
    @PostMapping("/make")
    ResponseEntity<Product> makeProduct(@RequestBody Product pdo){
        products.add(pdo);
        System.out.println("Eu adicionei um novo produto");
        return ResponseEntity.ok().body(pdo);
    }

    @Operation(summary = "Edita um produto", description = "Endpoint que faz editar um produto")
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Sucesso"),
                    @ApiResponse(responseCode = "500", description = "Erro interno")
            }
    )
    @PutMapping("/edit/{id}")
    ResponseEntity<Product> editProduct(@RequestBody Product pdo, @PathVariable Integer id){
        products.set(id, pdo);
        System.out.println("Eu editei produto existente");
        return ResponseEntity.ok().body(pdo);
    }

    @Operation(summary = "Deletar um produto", description = "Endpoint que faz deletar um produto")
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Sucesso"),
                    @ApiResponse(responseCode = "500", description = "Erro interno")
            }
    )
    @DeleteMapping(value = "/delete/{id}")
    ResponseEntity<String> deleteProduct(@PathVariable int id){
        products.remove(id);
        System.out.println("Eu deletei um produto!");
        return ResponseEntity.ok().body("Produto deletado com sucesso");
    }



}
