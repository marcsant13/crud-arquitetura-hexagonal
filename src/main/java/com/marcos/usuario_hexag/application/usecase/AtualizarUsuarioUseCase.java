package com.marcos.usuario_hexag.application.usecase;

import com.marcos.usuario_hexag.domain.model.Usuario;
import com.marcos.usuario_hexag.domain.repository.UsuarioRepository;

public class AtualizarUsuarioUseCase {

    private final UsuarioRepository repository;

    public AtualizarUsuarioUseCase(UsuarioRepository repository) {
        this.repository = repository;
    }

    public Usuario executar(Long id, String nome, String email){
        Usuario usuario = repository.buscarPorId(id);
        usuario.atualizar(nome, email);
        return repository.salvar(usuario);
    }
}
