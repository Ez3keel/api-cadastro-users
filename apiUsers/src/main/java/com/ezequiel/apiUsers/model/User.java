package com.ezequiel.apiUsers.model;

// O asterisco importa o Id, Column, Entity e GeneratedValue de uma vez
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity // Diz ao Spring/JPA (ORM): "Crie uma tabela no banco de dados baseada nesta classe"
@Table(name = "tb_users") //Isso diz ao Hibernate: "No java a classe é User, mas no Banco a tabela é tb_users"
@Getter // Lombok: Cria automaticamente todos os métodos get (getNome, getEmail...)
@Setter // Lombok: Cria automaticamente todos os métodos set (setNome, setEmail...)
@NoArgsConstructor // Lombok: Cria um construtor vazio (obrigatório para o JPA funcionar)
@AllArgsConstructor // Lombok: Cria um construtor com todos os campos (útil para testes)
public class User {
    @Id // Define que este campo é a Chave Primária (Primary Key) da tabela
    @GeneratedValue(strategy = GenerationType.IDENTITY) // O Banco de Dados vai gerar o ID sozinho (1, 2, 3...)
    private Long id;
    private String nome; // Será uma coluna comum de texto no banco

    @Column(unique = true) // Regra de Negócio: Não permite dois usuários com o mesmo e-mail
    private String email;

    //Trocar usando o BCRYPT para criptografar
    private String senha;
}
