package com.hachi.api.DTO.dashboard;

public class CompraDashboardRespostaDTO {
    private Integer idResgate;
    private Integer idUsuario;
    private String nomeCliente;
    private Integer idCodigo;
    private java.math.BigDecimal valor;
    private java.time.LocalDateTime dataHora;
    private java.time.LocalDate dataCompra;
    private Integer diaSemana;
    private Integer hora;

    public CompraDashboardRespostaDTO() {
    }

    public CompraDashboardRespostaDTO(Integer idResgate, Integer idUsuario, String nomeCliente, Integer idCodigo, java.math.BigDecimal valor, java.time.LocalDateTime dataHora, java.time.LocalDate dataCompra, Integer diaSemana, Integer hora) {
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

    public java.math.BigDecimal getValor() { return valor; }
    public void setValor(java.math.BigDecimal valor) { this.valor = valor; }

    public java.time.LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(java.time.LocalDateTime dataHora) { this.dataHora = dataHora; }

    public java.time.LocalDate getDataCompra() { return dataCompra; }
    public void setDataCompra(java.time.LocalDate dataCompra) { this.dataCompra = dataCompra; }

    public Integer getDiaSemana() { return diaSemana; }
    public void setDiaSemana(Integer diaSemana) { this.diaSemana = diaSemana; }

    public Integer getHora() { return hora; }
    public void setHora(Integer hora) { this.hora = hora; }
}
