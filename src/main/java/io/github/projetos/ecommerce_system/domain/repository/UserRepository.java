package io.github.projetos.ecommerce_system.domain.repository;

import io.github.projetos.ecommerce_system.domain.model.Usuario;
import org.springframework.stereotype.Repository;


public interface UserRepository {

    Usuario cadastrar(Usuario usuario);
}
a