package com.marcos.usuario_hexag.domain.exception;

public class UsuarioNaoEncontradoException extends RuntimeException{
    public UsuarioNaoEncontradoException(Long id) {
        super("Usuario Nao Encontrado: " + id);
    }
}
