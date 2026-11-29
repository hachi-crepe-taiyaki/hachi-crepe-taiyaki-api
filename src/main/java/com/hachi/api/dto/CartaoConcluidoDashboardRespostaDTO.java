package com.hachi.api.DTO;

import java.time.LocalDateTime;

public class CartaoConcluidoDashboardRespostaDTO {
    private Integer idConclusao;
    private Integer idUsuario;
    private String nomeCliente;
    private LocalDateTime dataConclusao;

    public CartaoConcluidoDashboardRespostaDTO() {
    }

    public CartaoConcluidoDashboardRespostaDTO(Integer idConclusao, Integer idUsuario, String nomeCliente, LocalDateTime dataConclusao) {
        this.idConclusao = idConclusao;
        this.idUsuario = idUsuario;
        this.nomeCliente = nomeCliente;
        this.dataConclusao = dataConclusao;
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
