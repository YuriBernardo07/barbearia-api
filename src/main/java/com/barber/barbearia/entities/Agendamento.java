package com.barber.barbearia.entities;

import com.barber.barbearia.enums.HorarioDisponivel;

import java.time.LocalDate;
import java.util.Objects;

public class Agendamento {

    private Long id;
    private LocalDate date;
    private HorarioDisponivel horarioDisponivel;
    private Cliente cliente;
    private Barbeiro barbeiro;

    public Agendamento(){

    }

    public Agendamento(Long id, LocalDate date, HorarioDisponivel horarioDisponivel, Cliente cliente, Barbeiro barbeiro) {
        this.id = id;
        this.date = date;
        this.horarioDisponivel = horarioDisponivel;
        this.cliente = cliente;
        this.barbeiro = barbeiro;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public HorarioDisponivel getHorarioDisponivel() {
        return horarioDisponivel;
    }

    public void setHorarioDisponivel(HorarioDisponivel horarioDisponivel) {
        this.horarioDisponivel = horarioDisponivel;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Barbeiro getBarbeiro() {
        return barbeiro;
    }

    public void setBarbeiro(Barbeiro barbeiro) {
        this.barbeiro = barbeiro;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Agendamento that = (Agendamento) o;
        return Objects.equals(id, that.id) && Objects.equals(date, that.date) && horarioDisponivel == that.horarioDisponivel && Objects.equals(cliente, that.cliente) && Objects.equals(barbeiro, that.barbeiro);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, date, horarioDisponivel, cliente, barbeiro);
    }
}
