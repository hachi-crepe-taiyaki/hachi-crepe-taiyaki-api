package com.hachi.api.DTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDate;

public class CompraDashboardRespostaDTO {
    private Integer idResgate;
    private Integer idUsuario;
    private String nomeCliente;
    private Integer idCodigo;
    private BigDecimal valor;
    private LocalDateTime dataHora;
    private LocalDate dataCompra;
    private Integer diaSemana;
    private Integer hora;

    public CompraDashboardRespostaDTO() {
    }

    public CompraDashboardRespostaDTO(Integer idResgate, Integer idUsuario, String nomeCliente, Integer idCodigo, BigDecimal valor, LocalDateTime dataHora, LocalDate dataCompra, Integer diaSemana, Integer hora) {
        this.idResgate = idResgate;
        this.idUsuario = idUsuario;
        this.nomeCliente = nomeCliente;
        this.idCodigo = idCodigo;
        this.valor = valor;
        this.dataHora = dataHora;
        this.dataCompra = dataCompra;
        this.diaSemana = diaSemana;
        this.hora = hora;
    }

    public Integer getIdResgate() { return idResgate; }

    public void setIdResgate(Integer idResgate) { this.idResgate = idResgate; }

    public Integer getIdUsuario() { return idUsuario; }

    public void setIdUsuario(Integer idUsuario) { this.idUsuario = idUsuario; }

    public String getNomeCliente() { return nomeCliente; }

    public void setNomeCliente(String nomeCliente) { this.nomeCliente = nomeCliente; }

    public Integer getIdCodigo() { return idCodigo; }

    public void setIdCodigo(Integer idCodigo) { this.idCodigo = idCodigo; }

    public BigDecimal getValor() { return valor; }

    public void setValor(BigDecimal valor) { this.valor = valor; }

    public LocalDateTime getDataHora() { return dataHora; }

    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }

    public LocalDate getDataCompra() { return dataCompra; }

    public void setDataCompra(LocalDate dataCompra) { this.dataCompra = dataCompra; }

    public Integer getDiaSemana() { return diaSemana; }

    public void setDiaSemana(Integer diaSemana) { this.diaSemana = diaSemana; }

    public Integer getHora() { return hora; }

    public void setHora(Integer hora) { this.hora = hora; }
}
