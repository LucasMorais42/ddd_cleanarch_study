package io.github.projetos.ecommerce_system.api.mapper.user;

import io.github.projetos.ecommerce_system.api.request.user.CreateUserRequest;
import io.github.projetos.ecommerce_system.api.response.user.CreateUserResponse;
import io.github.projetos.ecommerce_system.domain.model.Usuario;
import io.github.projetos.ecommerce_system.domain.valueobjects.Email;
import io.github.projetos.ecommerce_system.domain.valueobjects.SenhaHasheada;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public CreateUserResponse toResponse(Usuario usuario){
        return new CreateUserResponse(usuario.getNome(),usuario.getEmail().getValor());
    }

    public Usuario toEntity(CreateUserRequest request, SenhaHasheada senhaHasheada){
        return new Usuario(
                request.nome(),
                new Email(request.email()),
                request.login(),
                senhaHasheada
                );
    }
}
