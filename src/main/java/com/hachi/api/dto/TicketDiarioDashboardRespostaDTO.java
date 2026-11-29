package com.hachi.api.DTO;

import java.time.LocalDate;
import java.math.BigDecimal;

public class TicketDiarioDashboardRespostaDTO {
    private LocalDate dataCompra;
    private Long quantidadeCompras;
    private BigDecimal ticketMedio;
    private BigDecimal valorTotal;

    public TicketDiarioDashboardRespostaDTO() {
    }

    public TicketDiarioDashboardRespostaDTO(LocalDate dataCompra, Long quantidadeCompras, BigDecimal ticketMedio, BigDecimal valorTotal) {
        this.dataCompra = dataCompra;
        this.quantidadeCompras = quantidadeCompras;
        this.ticketMedio = ticketMedio;
        this.valorTotal = valorTotal;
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
