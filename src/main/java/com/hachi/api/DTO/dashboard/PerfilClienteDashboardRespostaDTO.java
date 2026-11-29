package com.hachi.api.DTO.dashboard;

public class PerfilClienteDashboardRespostaDTO {
    private Integer idUsuario;
    private String nome;
    private String telefone;
    private Integer idade;
    private String cidade;
    private String regiao;
    private Long quantidadeVisitas;
    private java.math.BigDecimal valorTotalGasto;
    private java.math.BigDecimal ticketMedio;
    private java.time.LocalDateTime ultimaCompra;

    public PerfilClienteDashboardRespostaDTO() {
    }

    public PerfilClienteDashboardRespostaDTO(Integer idUsuario, String nome, String telefone, Integer idade, String cidade, String regiao, Long quantidadeVisitas, java.math.BigDecimal valorTotalGasto, java.math.BigDecimal ticketMedio, java.time.LocalDateTime ultimaCompra) {
        this.idUsuario = idUsuario;
        this.nome = nome;
        this.telefone = telefone;
        this.idade = idade;
        this.cidade = cidade;
        this.regiao = regiao;
        this.quantidadeVisitas = quantidadeVisitas;
        this.valorTotalGasto = valorTotalGasto;
        this.ticketMedio = ticketMedio;
        this.ultimaCompra = ultimaCompra;
    }

    public Integer getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Integer idUsuario) { this.idUsuario = idUsuario; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public Integer getIdade() { return idade; }
    public void setIdade(Integer idade) { this.idade = idade; }

    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }

    public String getRegiao() { return regiao; }
    public void setRegiao(String regiao) { this.regiao = regiao; }

    public Long getQuantidadeVisitas() { return quantidadeVisitas; }
    public void setQuantidadeVisitas(Long quantidadeVisitas) { this.quantidadeVisitas = quantidadeVisitas; }

    public java.math.BigDecimal getValorTotalGasto() { return valorTotalGasto; }
    public void setValorTotalGasto(java.math.BigDecimal valorTotalGasto) { this.valorTotalGasto = valorTotalGasto; }

    public java.math.BigDecimal getTicketMedio() { return ticketMedio; }
    public void setTicketMedio(java.math.BigDecimal ticketMedio) { this.ticketMedio = ticketMedio; }

    public java.time.LocalDateTime getUltimaCompra() { return ultimaCompra; }
    public void setUltimaCompra(java.time.LocalDateTime ultimaCompra) { this.ultimaCompra = ultimaCompra; }
}
