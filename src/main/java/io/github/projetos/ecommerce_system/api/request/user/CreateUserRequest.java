package io.github.projetos.ecommerce_system.api.request.user;

public record CreateUserRequest(
        String nome,
        String email,
        String login,
        String senha ) {
}
