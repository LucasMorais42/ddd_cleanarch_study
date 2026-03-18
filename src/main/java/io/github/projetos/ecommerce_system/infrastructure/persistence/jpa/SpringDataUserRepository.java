package io.github.projetos.ecommerce_system.infrastructure.persistence.jpa;

import io.github.projetos.ecommerce_system.domain.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataUserRepository extends JpaRepository<Usuario, UUID> {
}
