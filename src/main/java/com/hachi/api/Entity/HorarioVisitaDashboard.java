package com.hachi.api.Entity;

import jakarta.persistence.*;


@Entity
@Table(name = "vw_dash_horarios_visitas")
@IdClass(HorarioVisitaDashboardId.class)
public class HorarioVisitaDashboard {

    @Id
    @Column(name = "dia_semana")
    private Integer diaSemana;

    @Column(name = "nome_dia")
    private String nomeDia;

    @Id
    @Column(name = "hora")
    private Integer hora;

    @Column(name = "quantidade_visitas")
    private Long quantidadeVisitas;

    public HorarioVisitaDashboard() {
    }

    public Integer getDiaSemana() { return diaSemana; }

    public void setDiaSemana(Integer diaSemana) { this.diaSemana = diaSemana; }

    public String getNomeDia() { return nomeDia; }

    public void setNomeDia(String nomeDia) { this.nomeDia = nomeDia; }

    public Integer getHora() { return hora; }

    public void setHora(Integer hora) { this.hora = hora; }

    public Long getQuantidadeVisitas() { return quantidadeVisitas; }

    public void setQuantidadeVisitas(Long quantidadeVisitas) { this.quantidadeVisitas = quantidadeVisitas; }
}
