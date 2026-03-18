package io.github.projetos.ecommerce_system.domain.valueobjects;

import jakarta.persistence.Embeddable;

@Embeddable
public class SenhaHasheada {

    private String valor;

    protected SenhaHasheada(){}
    public SenhaHasheada(String valor) {
        if(valor==null || valor.isBlank()){
            throw new IllegalArgumentException("Senha inválida.");
        }
        this.valor = valor;
    }

    public String getValor(){
        return valor;
    }


}
