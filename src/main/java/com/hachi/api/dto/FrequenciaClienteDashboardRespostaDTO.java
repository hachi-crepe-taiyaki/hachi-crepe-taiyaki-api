package com.hachi.api.DTO;

import java.time.LocalDateTime;

public class FrequenciaClienteDashboardRespostaDTO {
    private Integer idUsuario;
    private String nomeCliente;
    private Long quantidadeVisitas;
    private LocalDateTime primeiraVisita;
    private LocalDateTime ultimaVisita;

    public FrequenciaClienteDashboardRespostaDTO() {
    }

    public FrequenciaClienteDashboardRespostaDTO(Integer idUsuario, String nomeCliente, Long quantidadeVisitas, LocalDateTime primeiraVisita, LocalDateTime ultimaVisita) {
        this.idUsuario = idUsuario;
        this.nomeCliente = nomeCliente;
        this.quantidadeVisitas = quantidadeVisitas;
        this.primeiraVisita = primeiraVisita;
        this.ultimaVisita = ultimaVisita;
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
