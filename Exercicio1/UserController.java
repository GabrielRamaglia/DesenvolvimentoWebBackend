package com.ifsp.ex1.Exercicio1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<User> criar(@RequestBody User novoObjeto) {
        userService.add(novoObjeto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoObjeto);
    }

    @GetMapping("/{login}")
    public ResponseEntity<User> buscar(@PathVariable String login) {
        User user = userService.find(login);
        if (user != null) {
            return ResponseEntity.ok(user);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{login}")
    public ResponseEntity<Void> deletar(@PathVariable String login) {
        boolean removido = userService.remove(login);
        if (removido) {
            return ResponseEntity.noContent().build(); // 204
        }
        return ResponseEntity.notFound().build(); // 404
    }
}