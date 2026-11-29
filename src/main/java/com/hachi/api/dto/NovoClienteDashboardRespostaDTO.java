package com.hachi.api.DTO;

import java.time.LocalDateTime;
import java.time.LocalDate;

public class NovoClienteDashboardRespostaDTO {
    private Integer idUsuario;
    private String nome;
    private LocalDateTime criadoEm;
    private LocalDate dtNasc;
    private String cidade;
    private String regiao;

    public NovoClienteDashboardRespostaDTO() {
    }

    public NovoClienteDashboardRespostaDTO(Integer idUsuario, String nome, LocalDateTime criadoEm, LocalDate dtNasc, String cidade, String regiao) {
        this.idUsuario = idUsuario;
        this.nome = nome;
        this.criadoEm = criadoEm;
        this.dtNasc = dtNasc;
        this.cidade = cidade;
        this.regiao = regiao;
    }

    public Integer getIdUsuario() { return idUsuario; }

    public void setIdUsuario(Integer idUsuario) { this.idUsuario = idUsuario; }

    public String getNome() { return nome; }

    public void setNome(String nome) { this.nome = nome; }

    public LocalDateTime getCriadoEm() { return criadoEm; }

    public void setCriadoEm(LocalDateTime criadoEm) { this.criadoEm = criadoEm; }

    public LocalDate getDtNasc() { return dtNasc; }

    public void setDtNasc(LocalDate dtNasc) { this.dtNasc = dtNasc; }

    public String getCidade() { return cidade; }

    public void setCidade(String cidade) { this.cidade = cidade; }

    public String getRegiao() { return regiao; }

    public void setRegiao(String regiao) { this.regiao = regiao; }
}
