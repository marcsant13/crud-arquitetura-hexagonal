package com.marcos.usuario_hexag.application.usecase;

import com.marcos.usuario_hexag.domain.model.Usuario;
import com.marcos.usuario_hexag.domain.repository.UsuarioRepository;

public class CriarUsuarioUseCase {

    private final UsuarioRepository repository;


    public CriarUsuarioUseCase(UsuarioRepository repository) {
        this.repository = repository;
    }

    public Usuario executar(String nome, String email){
        Usuario usuario = new Usuario(nome, email);
        return repository.salvar(usuario);
    }
}
