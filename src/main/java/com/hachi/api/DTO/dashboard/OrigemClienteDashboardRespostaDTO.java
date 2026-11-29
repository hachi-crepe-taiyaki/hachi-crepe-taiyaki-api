package com.hachi.api.DTO.dashboard;

public class OrigemClienteDashboardRespostaDTO {
    private String localidade;
    private Long quantidadeClientes;

    public OrigemClienteDashboardRespostaDTO() {
    }

    public OrigemClienteDashboardRespostaDTO(String localidade, Long quantidadeClientes) {
        this.localidade = localidade;
        this.quantidadeClientes = quantidadeClientes;
    }

    public String getLocalidade() { return localidade; }
    public void setLocalidade(String localidade) { this.localidade = localidade; }

    public Long getQuantidadeClientes() { return quantidadeClientes; }
    public void setQuantidadeClientes(Long quantidadeClientes) { this.quantidadeClientes = quantidadeClientes; }
}
