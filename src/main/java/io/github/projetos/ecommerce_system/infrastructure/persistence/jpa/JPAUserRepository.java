package io.github.projetos.ecommerce_system.infrastructure.persistence.jpa;

import io.github.projetos.ecommerce_system.domain.model.Usuario;
import io.github.projetos.ecommerce_system.domain.repository.UserRepository;
import org.springframework.stereotype.Repository;

@Repository
public class JPAUserRepository implements UserRepository {

    private final SpringDataUserRepository springDataUserRepository;

    public JPAUserRepository(SpringDataUserRepository springDataUserRepository){
        this.springDataUserRepository = springDataUserRepository;
    }


    @Override
    public Usuario cadastrar(Usuario usuario) {
        return springDataUserRepository.save(usuario);
    }
}
