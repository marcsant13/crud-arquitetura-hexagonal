package com.marcos.usuario_hexag.application.usecase;

import com.marcos.usuario_hexag.domain.model.Usuario;
import com.marcos.usuario_hexag.domain.repository.UsuarioRepository;

public class BuscarUsuarioUseCase {

    private final UsuarioRepository repository;

    public BuscarUsuarioUseCase(UsuarioRepository repository) {
        this.repository = repository;
    }

    public Usuario executar(Long id){
        return repository.buscarPorId(id);
    }
}
