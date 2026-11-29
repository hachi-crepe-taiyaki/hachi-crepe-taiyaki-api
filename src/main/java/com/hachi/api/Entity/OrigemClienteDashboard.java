package com.hachi.api.Entity;

import jakarta.persistence.*;


@Entity
@Table(name = "vw_dash_origem_clientes")
public class OrigemClienteDashboard {

    @Id
    @Column(name = "localidade")
    private String localidade;

    @Column(name = "quantidade_clientes")
    private Long quantidadeClientes;

    public OrigemClienteDashboard() {
    }

    public String getLocalidade() { return localidade; }

    public void setLocalidade(String localidade) { this.localidade = localidade; }

    public Long getQuantidadeClientes() { return quantidadeClientes; }

    public void setQuantidadeClientes(Long quantidadeClientes) { this.quantidadeClientes = quantidadeClientes; }
}
