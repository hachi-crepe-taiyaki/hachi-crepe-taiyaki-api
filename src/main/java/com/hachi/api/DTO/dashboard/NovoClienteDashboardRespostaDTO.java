package com.hachi.api.DTO.dashboard;

public class NovoClienteDashboardRespostaDTO {
    private Integer idUsuario;
    private String nome;
    private java.time.LocalDateTime criadoEm;
    private java.time.LocalDate dtNasc;
    private String cidade;
    private String regiao;

    public NovoClienteDashboardRespostaDTO() {
    }

    public NovoClienteDashboardRespostaDTO(Integer idUsuario, String nome, java.time.LocalDateTime criadoEm, java.time.LocalDate dtNasc, String cidade, String regiao) {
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

    public java.time.LocalDateTime getCriadoEm() { return criadoEm; }
    public void setCriadoEm(java.time.LocalDateTime criadoEm) { this.criadoEm = criadoEm; }

    public java.time.LocalDate getDtNasc() { return dtNasc; }
    public void setDtNasc(java.time.LocalDate dtNasc) { this.dtNasc = dtNasc; }

    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }

    public String getRegiao() { return regiao; }
    public void setRegiao(String regiao) { this.regiao = regiao; }
}
