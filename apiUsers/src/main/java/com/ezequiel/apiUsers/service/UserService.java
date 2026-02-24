package com.ezequiel.apiUsers.service;

import com.ezequiel.apiUsers.model.User;
// Importação necessária para o @Service
import com.ezequiel.apiUsers.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Essencial! Diz ao Spring que esta é uma classe de serviço (Componente)
public class UserService {
    // O 'final' garante que a referência ao repository não mude após ser criada
    private final UserRepository repository;

    // Construtor: É assim que o Spring injeta o UserRepository aqui dentro.
    // Como só tem um construtor, o @Autowired é opcional.
    public  UserService(UserRepository repository){
        this.repository = repository;
    }

    // CREATE: Recebe um objeto User e usa o metodo save do JPA para persistir no banco
    public User criar(User user) {
        return repository.save(user);
    }

    // READ (Todos): Busca todos os usuários cadastrados na tabela
    public List<User> listar(){
        return repository.findAll();
    }

    // UPDATE: Este metodo é o mais complexo. Ele primeiro busca, altera e depois salva.
    public User atualizar(Long id, User userAtualizado){
        // Busca o usuário pelo ID. Se não achar, lança uma exceção (erro).
        // Isso evita que você tente atualizar algo que não existe.
        User user = repository.findById(id)
                .orElseThrow( () -> new RuntimeException("Usuário não encontrado"));

        // Se achou, atualizamos os dados do usuário antigo com os novos dados recebidos
        user.setNome(userAtualizado.getNome());
        user.setEmail(userAtualizado.getEmail());
        user.setSenha(userAtualizado.getSenha()); // Detalhe: futuramente aqui terá o BCrypt

        // Ao salvar um objeto que JÁ POSSUI um ID, o JPA(ORM) entende que deve fazer um UPDATE, não um INSERT
        return repository.save(user);
    }

    // DELETE: Remove o registro do banco de dados baseado no ID informado
    public void deletar(Long id) {
        repository.deleteById(id);
    }

}
