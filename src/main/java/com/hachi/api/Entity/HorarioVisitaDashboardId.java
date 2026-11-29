package com.hachi.api.Entity;

import java.io.Serializable;
import java.util.Objects;

public class HorarioVisitaDashboardId implements Serializable {
    private Integer diaSemana;
    private Integer hora;

    public HorarioVisitaDashboardId() {
    }

    public HorarioVisitaDashboardId(Integer diaSemana, Integer hora) {
        this.diaSemana = diaSemana;
        this.hora = hora;
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) return true;
        if (!(objeto instanceof HorarioVisitaDashboardId)) return false;
        HorarioVisitaDashboardId outro = (HorarioVisitaDashboardId) objeto;
        return Objects.equals(diaSemana, outro.diaSemana) && Objects.equals(hora, outro.hora);
    }

    @Override
    public int hashCode() { return Objects.hash(diaSemana, hora); }
}
