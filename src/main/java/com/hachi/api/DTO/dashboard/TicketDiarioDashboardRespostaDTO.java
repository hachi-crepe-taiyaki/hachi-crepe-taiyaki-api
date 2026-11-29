package com.hachi.api.DTO.dashboard;

public class TicketDiarioDashboardRespostaDTO {
    private java.time.LocalDate dataCompra;
    private Long quantidadeCompras;
    private java.math.BigDecimal ticketMedio;
    private java.math.BigDecimal valorTotal;

    public TicketDiarioDashboardRespostaDTO() {
    }

    public TicketDiarioDashboardRespostaDTO(java.time.LocalDate dataCompra, Long quantidadeCompras, java.math.BigDecimal ticketMedio, java.math.BigDecimal valorTotal) {
        this.dataCompra = dataCompra;
        this.quantidadeCompras = quantidadeCompras;
        this.ticketMedio = ticketMedio;
        this.valorTotal = valorTotal;
    }

    public java.time.LocalDate getDataCompra() { return dataCompra; }
    public void setDataCompra(java.time.LocalDate dataCompra) { this.dataCompra = dataCompra; }

    public Long getQuantidadeCompras() { return quantidadeCompras; }
    public void setQuantidadeCompras(Long quantidadeCompras) { this.quantidadeCompras = quantidadeCompras; }

    public java.math.BigDecimal getTicketMedio() { return ticketMedio; }
    public void setTicketMedio(java.math.BigDecimal ticketMedio) { this.ticketMedio = ticketMedio; }

    public java.math.BigDecimal getValorTotal() { return valorTotal; }
    public void setValorTotal(java.math.BigDecimal valorTotal) { this.valorTotal = valorTotal; }
}
