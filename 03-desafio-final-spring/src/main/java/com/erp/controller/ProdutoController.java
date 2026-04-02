package com.erp.controller;

import com.erp.model.Produto;
import com.erp.service.ProdutoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Define que esta classe é um controlador de API REST
@RequestMapping("/produtos") // Define a rota base da URL
@RequiredArgsConstructor
public class ProdutoController {

    private final ProdutoService service;

    @GetMapping // GET /produtos
    public List<Produto> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/{id}") // GET /produtos/{id}
    public ResponseEntity<Produto> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok) // Se achar, retorna 200 OK
                .orElse(ResponseEntity.notFound().build()); // Se não achar, retorna 404
    }

    @PostMapping // POST /produtos
    public ResponseEntity<Produto> salvar(@RequestBody Produto produto) {
        Produto salvo = service.salvar(produto);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo); // Retorna 201 Created
    }

    @PutMapping("/{id}") // PUT /produtos/{id}
    public ResponseEntity<Produto> atualizar(@PathVariable Long id, @RequestBody Produto produto) {
        return service.atualizar(id, produto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}") // DELETE /produtos/{id}
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (service.deletar(id)) {
            return ResponseEntity.noContent().build(); // Retorna 204 No Content
        }
        return ResponseEntity.notFound().build(); // Retorna 404 Not Found
    }
}