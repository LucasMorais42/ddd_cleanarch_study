package io.github.projetos.ecommerce_system.domain.model;

import io.github.projetos.ecommerce_system.domain.valueobjects.Email;
import io.github.projetos.ecommerce_system.domain.valueobjects.SenhaHasheada;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table (name="usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String nome;

    @Embedded
    @AttributeOverride(
            name = "valor",
            column = @Column(name = "email")
    )
    private Email email;

    private String login;

    @Embedded
    @AttributeOverride(
            name = "valor",
            column = @Column(name = "senha_hasheada")
    )
    private SenhaHasheada senhaHasheada;

    protected Usuario(){}

    public Usuario(String nome, Email email, String login, SenhaHasheada senhaHasheada){
        this.nome = nome;
        this.email = email;
        this.senhaHasheada = senhaHasheada;
        this.login = login;
    }

    public void mudarSenha(SenhaHasheada senhaHasheada){
       this.senhaHasheada = senhaHasheada;
    }

    public void mudarEmail(Email email){
        this.email = email;
    }

    public Email getEmail(){
        return email;
    }

    public SenhaHasheada getSenhaHasheada(){
        return senhaHasheada;
    }

    public String getNome(){return nome;}


}
