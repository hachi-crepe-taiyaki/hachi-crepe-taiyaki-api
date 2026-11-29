package com.hachi.api.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.time.LocalDate;

@Entity
@Table(name = "vw_dash_novos_clientes")
public class NovoClienteDashboard {

    @Id
    @Column(name = "idUsuario")
    private Integer idUsuario;

    @Column(name = "nome")
    private String nome;

    @Column(name = "criado_em")
    private LocalDateTime criadoEm;

    @Column(name = "dt_nasc")
    private LocalDate dtNasc;

    @Column(name = "cidade")
    private String cidade;

    @Column(name = "regiao")
    private String regiao;

    public NovoClienteDashboard() {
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
