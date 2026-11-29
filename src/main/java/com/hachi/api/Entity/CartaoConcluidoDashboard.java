package com.hachi.api.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "vw_dash_cartoes_concluidos")
public class CartaoConcluidoDashboard {

    @Id
    @Column(name = "idConclusao")
    private Integer idConclusao;

    @Column(name = "idUsuario")
    private Integer idUsuario;

    @Column(name = "nomeCliente")
    private String nomeCliente;

    @Column(name = "data_conclusao")
    private LocalDateTime dataConclusao;

    public CartaoConcluidoDashboard() {
    }

    public Integer getIdConclusao() { return idConclusao; }

    public void setIdConclusao(Integer idConclusao) { this.idConclusao = idConclusao; }

    public Integer getIdUsuario() { return idUsuario; }

    public void setIdUsuario(Integer idUsuario) { this.idUsuario = idUsuario; }

    public String getNomeCliente() { return nomeCliente; }

    public void setNomeCliente(String nomeCliente) { this.nomeCliente = nomeCliente; }

    public LocalDateTime getDataConclusao() { return dataConclusao; }

    public void setDataConclusao(LocalDateTime dataConclusao) { this.dataConclusao = dataConclusao; }
}
