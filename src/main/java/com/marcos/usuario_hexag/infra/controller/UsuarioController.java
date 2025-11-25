package com.marcos.usuario_hexag.infra.controller;

import com.marcos.usuario_hexag.application.usecase.AtualizarUsuarioUseCase;
import com.marcos.usuario_hexag.application.usecase.BuscarUsuarioUseCase;
import com.marcos.usuario_hexag.application.usecase.CriarUsuarioUseCase;
import com.marcos.usuario_hexag.application.usecase.DeletarUsuarioUseCase;
import com.marcos.usuario_hexag.domain.model.Usuario;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final CriarUsuarioUseCase criar;
    private final BuscarUsuarioUseCase buscar;
    private final AtualizarUsuarioUseCase atualizar;
    private final DeletarUsuarioUseCase deletar;

    public UsuarioController(CriarUsuarioUseCase criar, BuscarUsuarioUseCase buscar, AtualizarUsuarioUseCase atualizar, DeletarUsuarioUseCase deletar) {
        this.criar = criar;
        this.buscar = buscar;
        this.atualizar = atualizar;
        this.deletar = deletar;
    }

    @PostMapping
    public ResponseEntity<Usuario> criar(@RequestBody Usuario usuario){
        var usuarioCriado = criar.executar(usuario.getNome(), usuario.getEmail());
        return ResponseEntity.ok(usuarioCriado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscar(@PathVariable Long id){
        var usuarioBuscado = buscar.executar(id);
        return ResponseEntity.ok(usuarioBuscado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Usuario> atualizar(@PathVariable Long id, @RequestBody Usuario usuario) {
        var usuarioAtualizado = atualizar.executar(id, usuario.getNome(), usuario.getEmail());
        return ResponseEntity.ok(usuarioAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity.HeadersBuilder<?> deletar(@PathVariable Long id) {
        deletar.executar(id);
        return ResponseEntity.noContent();
    }

}
