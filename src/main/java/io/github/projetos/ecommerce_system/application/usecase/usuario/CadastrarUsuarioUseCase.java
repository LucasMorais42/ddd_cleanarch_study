package io.github.projetos.ecommerce_system.application.usecase.usuario;

import io.github.projetos.ecommerce_system.api.mapper.user.UserMapper;
import io.github.projetos.ecommerce_system.api.request.user.CreateUserRequest;
import io.github.projetos.ecommerce_system.api.response.user.CreateUserResponse;
import io.github.projetos.ecommerce_system.domain.model.Usuario;
import io.github.projetos.ecommerce_system.domain.repository.UserRepository;
import io.github.projetos.ecommerce_system.domain.valueobjects.SenhaHasheada;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class CadastrarUsuarioUseCase {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public CadastrarUsuarioUseCase(UserRepository userRepository, UserMapper userMapper, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
    }

    public CreateUserResponse executar(CreateUserRequest userRequest){
        SenhaHasheada senhaHasheada = new SenhaHasheada(passwordEncoder.encode(userRequest.senha()));
        Usuario usuario = userMapper.toEntity(userRequest, senhaHasheada);
        userRepository.cadastrar(usuario);
        return userMapper.toResponse(usuario);
    }
}
