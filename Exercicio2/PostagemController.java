package com.ifsp.ex1.Exercicio2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostagemController {

    @Autowired
    private PostagemService postagemService;

    @GetMapping
    public ResponseEntity<List<Postagem>> listarTodos() {
        return ResponseEntity.ok(postagemService.findAll());
    }

    @PostMapping
    public ResponseEntity<Postagem> criar(@RequestBody Postagem novaPostagem) {
        postagemService.add(novaPostagem);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaPostagem);

    @GetMapping("/{idd}")
    public ResponseEntity<Postagem> buscar(@PathVariable int id) {
        Postagem post = postagemService.search(id);
        if (post != null) {
            return ResponseEntity.ok(post);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Postagem> atualizar(@PathVariable int id, @RequestBody Postagem postAtualizado) {
        Postagem atualizado = postagemService.update(id, postAtualizado);
        if (atualizado != null) {
            return ResponseEntity.ok(atualizado);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable int id) {
        boolean removido = postagemService.remove(id);
        if (removido) {
            return ResponseEntity.noContent().build(); // Retorna 204 No Content
        }
        return ResponseEntity.notFound().build(); // Retorna 404 Not Found
    }
}