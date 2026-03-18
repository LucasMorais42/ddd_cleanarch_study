package io.github.projetos.ecommerce_system.api.controller;

import io.github.projetos.ecommerce_system.api.request.user.CreateUserRequest;
import io.github.projetos.ecommerce_system.api.response.user.CreateUserResponse;
import io.github.projetos.ecommerce_system.application.usecase.usuario.CadastrarUsuarioUseCase;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/user")
@RestController
public class UserController {

    private final CadastrarUsuarioUseCase cadastrarUsuarioUseCase;

    public UserController(CadastrarUsuarioUseCase cadastrarUsuarioUseCase){
        this.cadastrarUsuarioUseCase = cadastrarUsuarioUseCase;
    }

    @PostMapping
    public CreateUserResponse cadastrarUsuario(@Valid @RequestBody CreateUserRequest userRequest){
        return cadastrarUsuarioUseCase.executar(userRequest);
    }
}
