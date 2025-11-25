package com.marcos.usuario_hexag.infra.mapper;

import com.marcos.usuario_hexag.domain.model.Usuario;
import com.marcos.usuario_hexag.infra.entity.UsuarioEntity;

public class UsuarioMapper {

    public static Usuario toDomain(UsuarioEntity entity){
        return new Usuario(
                entity.getId(),
                entity.getNome(),
                entity.getEmail()
        );
    }

    public static UsuarioEntity toEntity(Usuario usuario){
        UsuarioEntity entity = new UsuarioEntity();
        entity.setId(usuario.getId());
        entity.setNome(usuario.getNome());
        entity.setEmail(usuario.getEmail());
        return entity;
    }

}
