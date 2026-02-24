// Define o pacote onde esta interface está localizada
package com.ezequiel.apiUsers.repository;

// Importa a entidade User (o modelo da tabela)
import com.ezequiel.apiUsers.model.User;
// Importa a interface do Spring Data JPA que contém os métodos prontos
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Interface de repositório para a entidade User.
 * JpaRepository recebe dois parâmetros genéricos:
 * 1. O tipo da Entidade (User)
 * 2. O tipo do ID da Entidade (Long)
 */
public interface UserRepository extends JpaRepository<User, Long> {
}

/**
 * Ao herdar de JpaRepository, o Spring injeta automaticamente
 * métodos que cobrem 90% das necessidades de um sistema. Os principais são:
 *save(User user): Se o usuário não tiver ID, ele faz um INSERT. Se já tiver, faz um UPDATE.
 *
 * findById(Long id): Busca um usuário pelo ID. Ele retorna um Optional<User>,
 * o que evita erros de "NullPointerException".
 * findAll(): Retorna uma List<User> com todos os registros da tabela.
 * deleteById(Long id): Remove o usuário do banco pelo ID informado.
 * existsById(Long id): Retorna um booleano (true/false) se o registro existe.
 * count(): Retorna a quantidade total de usuários cadastrados.
 */
