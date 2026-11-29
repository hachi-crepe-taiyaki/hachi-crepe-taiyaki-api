package com.hachi.api.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "vw_dash_frequencia_clientes")
public class FrequenciaClienteDashboard {

    @Id
    @Column(name = "idUsuario")
    private Integer idUsuario;

    @Column(name = "nomeCliente")
    private String nomeCliente;

    @Column(name = "quantidade_visitas")
    private Long quantidadeVisitas;

    @Column(name = "primeira_visita")
    private LocalDateTime primeiraVisita;

    @Column(name = "ultima_visita")
    private LocalDateTime ultimaVisita;

    public FrequenciaClienteDashboard() {
    }

    public Integer getIdUsuario() { return idUsuario; }

    public void setIdUsuario(Integer idUsuario) { this.idUsuario = idUsuario; }

    public String getNomeCliente() { return nomeCliente; }

    public void setNomeCliente(String nomeCliente) { this.nomeCliente = nomeCliente; }

    public Long getQuantidadeVisitas() { return quantidadeVisitas; }

    public void setQuantidadeVisitas(Long quantidadeVisitas) { this.quantidadeVisitas = quantidadeVisitas; }

    public LocalDateTime getPrimeiraVisita() { return primeiraVisita; }

    public void setPrimeiraVisita(LocalDateTime primeiraVisita) { this.primeiraVisita = primeiraVisita; }

    public LocalDateTime getUltimaVisita() { return ultimaVisita; }

    public void setUltimaVisita(LocalDateTime ultimaVisita) { this.ultimaVisita = ultimaVisita; }
}
