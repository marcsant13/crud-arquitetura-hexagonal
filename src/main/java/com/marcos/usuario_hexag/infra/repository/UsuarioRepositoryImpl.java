package com.marcos.usuario_hexag.infra.repository;

import com.marcos.usuario_hexag.domain.exception.UsuarioNaoEncontradoException;
import com.marcos.usuario_hexag.domain.model.Usuario;
import com.marcos.usuario_hexag.domain.repository.UsuarioRepository;
import com.marcos.usuario_hexag.infra.entity.UsuarioEntity;
import com.marcos.usuario_hexag.infra.jpa.UsuarioJpaRepository;
import com.marcos.usuario_hexag.infra.mapper.UsuarioMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UsuarioRepositoryImpl implements UsuarioRepository {

    private final UsuarioJpaRepository jpa;

    public UsuarioRepositoryImpl(UsuarioJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Usuario salvar(Usuario usuario) {
        UsuarioEntity entity = UsuarioMapper.toEntity(usuario);
        UsuarioEntity salvo = jpa.save(entity);
        return UsuarioMapper.toDomain(salvo);
    }

    @Override
    public Usuario buscarPorId(Long id) {
        UsuarioEntity entity = jpa.findById(id).orElseThrow(() -> new UsuarioNaoEncontradoException(id));
        return UsuarioMapper.toDomain(entity);
    }

    @Override
    public List<Usuario> buscarTodos() {
        return jpa
                .findAll()
                .stream()
                .map(UsuarioMapper::toDomain)
                .toList();
    }

    @Override
    public void deletar(Long id) {
        if (!jpa.existsById(id)){
            throw new UsuarioNaoEncontradoException(id);
        }

        jpa.deleteById(id);
    }
}
