package com.barber.barbearia.entities;

import java.util.Objects;

public class Barbeiro {

    private Long id;
    private String nome;
    private String email;

    public Barbeiro(){

    }

    public Barbeiro(Long id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Barbeiro barbeiro = (Barbeiro) o;
        return Objects.equals(id, barbeiro.id) && Objects.equals(nome, barbeiro.nome) && Objects.equals(email, barbeiro.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nome, email);
    }
}
