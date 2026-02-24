package com.ezequiel.apiUsers.controller;

import com.ezequiel.apiUsers.model.User;
import com.ezequiel.apiUsers.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service){
        this.service = service;
    }

    @PostMapping
    public User criar(@RequestBody User user) {
        return service.criar(user);
    }

    @GetMapping
    public List<User> listar() {
        return service.listar();
    }

    @PutMapping("/{id}")
    public User atualizar(@PathVariable Long id, @RequestBody User user) {
        return service.atualizar(id, user);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }

}

/**
 * Para testar a API acesse a URL: http://localhost:8080/users
 *
 * Para testar o POST:
 * http://localhost:8080/users
 * {
 *   "nome": "Ezequiel",
 *   "email": "ezequiel@email.com",
 *   "senha": "123456"
 * }
 *
 * GET - Listar Usuários:
 *
 * Listar usuários (GET)
 *GET - http://localhost:8080/users
 *
 * Atualizar usuários(PUT)
 * enviar o id do personagem no PARAMS
 * PUT http://localhost:8080/users/1
 *
 * Deletar (DELETE)
 *  * enviar o id do personagem no PARAMS
 * DELETE http://localhost:8080/users/1
 *
 *PARA ACESSAR O CONSOLE DO H2 QUE É O DB EM MEMÓRIA
 *  http://localhost:8080/h2-console
 *  JDBC URL: jdbc:h2:mem:testdb
 *
 *
 * - PRÓXIMAS FUNCIONALIDADES QUE VOU IMPLEMENTAR
 * Criptografar senha com BCRYPT
 * Criar DTO
 * Criar tratamento global de exceções
 * Criar testes
 * Implementar autenticação com JWT
 *  Migrar para PostgreSQl
 */
