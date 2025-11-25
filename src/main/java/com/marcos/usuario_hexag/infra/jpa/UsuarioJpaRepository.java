package com.marcos.usuario_hexag.infra.jpa;

import com.marcos.usuario_hexag.infra.entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioJpaRepository extends JpaRepository<UsuarioEntity, Long> {
}
