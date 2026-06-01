package com.barber.barbearia.enums;

import java.time.LocalTime;

public enum HorarioDisponivel {

    H08_00(LocalTime.of(8, 0)),
    H08_30(LocalTime.of(8, 30)),
    H09_00(LocalTime.of(9, 0)),
    H09_30(LocalTime.of(9, 30));

    private final LocalTime horario;

    HorarioDisponivel(LocalTime horario) {
        this.horario = horario;
    }

    public LocalTime getHorario() {
        return horario;
    }

}
