package com.hachi.api.Entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDate;

@Entity
@Table(name = "vw_dash_compras")
public class CompraDashboard {

    @Id
    @Column(name = "idResgate")
    private Integer idResgate;

    @Column(name = "idUsuario")
    private Integer idUsuario;

    @Column(name = "nomeCliente")
    private String nomeCliente;

    @Column(name = "idCodigo")
    private Integer idCodigo;

    @Column(name = "valor")
    private BigDecimal valor;

    @Column(name = "data_hora")
    private LocalDateTime dataHora;

    @Column(name = "data_compra")
    private LocalDate dataCompra;

    @Column(name = "dia_semana")
    private Integer diaSemana;

    @Column(name = "hora")
    private Integer hora;

    public CompraDashboard() {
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
