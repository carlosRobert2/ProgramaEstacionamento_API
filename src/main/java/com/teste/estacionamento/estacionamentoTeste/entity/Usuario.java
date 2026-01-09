
package com.teste.estacionamento.estacionamentoTeste.entity;

//troquei Entity por *, ou seja, jakarta.persistence.entity por jakarta.persistence.*
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import javax.management.relation.Role;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "usuarios")
public class Usuario implements Serializable {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name="username",length = 100)
    @NotBlank(message = "CAMPO OBRIGATÓRIO!")
    private String username;

    @NotBlank(message = "CAMPO OBRIGATÓRIO!")
    @Column(name= "password",length = 200)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name="role",nullable = false,length = 25)
    private Role role;

    public enum Role{
        ROLE_ADMIN, ROLE_CLIENTE
    }

    @Column(name="data_criacao")
    private LocalDateTime dataCriacao;

    @Column(name = "data_modificacao")
    private LocalDateTime dataModificacao;

    @Column(name="criado_por")
    private String criadoPor;

    @Column(name="modificacao_por")
    private String modificadoPor;



}
