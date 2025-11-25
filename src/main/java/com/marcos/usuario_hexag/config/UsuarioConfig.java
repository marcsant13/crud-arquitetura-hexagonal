package com.marcos.usuario_hexag.config;

import com.marcos.usuario_hexag.application.usecase.AtualizarUsuarioUseCase;
import com.marcos.usuario_hexag.application.usecase.BuscarUsuarioUseCase;
import com.marcos.usuario_hexag.application.usecase.CriarUsuarioUseCase;
import com.marcos.usuario_hexag.application.usecase.DeletarUsuarioUseCase;
import com.marcos.usuario_hexag.domain.repository.UsuarioRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UsuarioConfig {

    @Bean
    public CriarUsuarioUseCase criarUsuarioUseCase(UsuarioRepository usuarioRepository) {
        return new CriarUsuarioUseCase(usuarioRepository);
    }

    @Bean
    public BuscarUsuarioUseCase buscarUsuarioUseCase(UsuarioRepository usuarioRepository) {
        return new BuscarUsuarioUseCase(usuarioRepository);
    }

    @Bean
    public AtualizarUsuarioUseCase atualizarUsuarioUseCase(UsuarioRepository usuarioRepository) {
        return new AtualizarUsuarioUseCase(usuarioRepository);
    }

    @Bean
    public DeletarUsuarioUseCase deletarUsuarioUseCase(UsuarioRepository usuarioRepository) {
        return new DeletarUsuarioUseCase(usuarioRepository);
    }

}
