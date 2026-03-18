package io.github.projetos.ecommerce_system.domain.valueobjects;

import jakarta.persistence.Embeddable;

@Embeddable
public class Email {

    private static final String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
    private String valor;

    public Email(String valor){
        if(!valor.matches(regex)){
            throw new IllegalArgumentException("Email inválido");
        }
        this.valor = valor;
    }

    protected Email(){}

    public String getValor(){
        return valor;
    }
}
