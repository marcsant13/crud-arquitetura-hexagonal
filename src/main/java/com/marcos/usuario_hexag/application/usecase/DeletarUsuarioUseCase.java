package com.marcos.usuario_hexag.application.usecase;

import com.marcos.usuario_hexag.domain.repository.UsuarioRepository;

public class DeletarUsuarioUseCase {

    private final UsuarioRepository repository;

    public DeletarUsuarioUseCase(UsuarioRepository repository) {
        this.repository = repository;
    }

    public void executar(Long id){
        repository.deletar(id);
    }

}
