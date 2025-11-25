package com.marcos.usuario_hexag.domain.repository;

import com.marcos.usuario_hexag.domain.model.Usuario;

import java.util.List;

public interface UsuarioRepository {
    Usuario salvar(Usuario usuario);
    Usuario buscarPorId(Long id);
    List<Usuario> buscarTodos();
    void deletar(Long id);
}
