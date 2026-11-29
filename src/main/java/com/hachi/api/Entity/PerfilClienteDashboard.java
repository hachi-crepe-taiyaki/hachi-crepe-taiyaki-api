package com.hachi.api.Entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "vw_dash_perfil_clientes")
public class PerfilClienteDashboard {

    @Id
    @Column(name = "idUsuario")
    private Integer idUsuario;

    @Column(name = "nome")
    private String nome;

    @Column(name = "telefone")
    private String telefone;

    @Column(name = "idade")
    private Integer idade;

    @Column(name = "cidade")
    private String cidade;

    @Column(name = "regiao")
    private String regiao;

    @Column(name = "quantidade_visitas")
    private Long quantidadeVisitas;

    @Column(name = "valor_total_gasto")
    private BigDecimal valorTotalGasto;

    @Column(name = "ticket_medio")
    private BigDecimal ticketMedio;

    @Column(name = "ultima_compra")
    private LocalDateTime ultimaCompra;

    public PerfilClienteDashboard() {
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

    public BigDecimal getValorTotalGasto() { return valorTotalGasto; }

    public void setValorTotalGasto(BigDecimal valorTotalGasto) { this.valorTotalGasto = valorTotalGasto; }

    public BigDecimal getTicketMedio() { return ticketMedio; }

    public void setTicketMedio(BigDecimal ticketMedio) { this.ticketMedio = ticketMedio; }

    public LocalDateTime getUltimaCompra() { return ultimaCompra; }

    public void setUltimaCompra(LocalDateTime ultimaCompra) { this.ultimaCompra = ultimaCompra; }
}
