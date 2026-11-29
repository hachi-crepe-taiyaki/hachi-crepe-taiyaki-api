package com.hachi.api.Entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.math.BigDecimal;

@Entity
@Table(name = "vw_dash_ticket_diario")
public class TicketDiarioDashboard {

    @Id
    @Column(name = "data_compra")
    private LocalDate dataCompra;

    @Column(name = "quantidade_compras")
    private Long quantidadeCompras;

    @Column(name = "ticket_medio")
    private BigDecimal ticketMedio;

    @Column(name = "valor_total")
    private BigDecimal valorTotal;

    public TicketDiarioDashboard() {
    }

    public LocalDate getDataCompra() { return dataCompra; }

    public void setDataCompra(LocalDate dataCompra) { this.dataCompra = dataCompra; }

    public Long getQuantidadeCompras() { return quantidadeCompras; }

    public void setQuantidadeCompras(Long quantidadeCompras) { this.quantidadeCompras = quantidadeCompras; }

    public BigDecimal getTicketMedio() { return ticketMedio; }

    public void setTicketMedio(BigDecimal ticketMedio) { this.ticketMedio = ticketMedio; }

    public BigDecimal getValorTotal() { return valorTotal; }

    public void setValorTotal(BigDecimal valorTotal) { this.valorTotal = valorTotal; }
}
