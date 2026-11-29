package com.hachi.api.DTO.dashboard;

public class HorarioVisitaDashboardRespostaDTO {
    private Integer diaSemana;
    private String nomeDia;
    private Integer hora;
    private Long quantidadeVisitas;

    public HorarioVisitaDashboardRespostaDTO() {
    }

    public HorarioVisitaDashboardRespostaDTO(Integer diaSemana, String nomeDia, Integer hora, Long quantidadeVisitas) {
        this.diaSemana = diaSemana;
        this.nomeDia = nomeDia;
        this.hora = hora;
        this.quantidadeVisitas = quantidadeVisitas;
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
