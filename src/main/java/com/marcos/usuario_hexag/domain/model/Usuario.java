package com.marcos.usuario_hexag.domain.model;

public class Usuario {

    private Long id;
    private String nome;
    private String email;

    public Usuario(String nome, String email) {
        validar(nome, email);
        this.nome = nome;
        this.email = email;
    }

    public Usuario(Long id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public void validar(String nome, String email){
        if (nome == null || nome.isBlank()){
            throw new IllegalArgumentException("Nome invalido");
        }

        if (email == null || !email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$\n")){
            throw new IllegalArgumentException("Email invalido");
        }
    }

    public void atualizar(String nome, String email) {
        validar(nome, email);
        this.nome = nome;
        this.email = email;
    }

}
