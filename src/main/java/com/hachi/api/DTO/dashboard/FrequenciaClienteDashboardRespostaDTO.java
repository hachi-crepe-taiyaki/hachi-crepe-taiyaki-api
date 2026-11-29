package com.hachi.api.DTO.dashboard;

public class FrequenciaClienteDashboardRespostaDTO {
    private Integer idUsuario;
    private String nomeCliente;
    private Long quantidadeVisitas;
    private java.time.LocalDateTime primeiraVisita;
    private java.time.LocalDateTime ultimaVisita;

    public FrequenciaClienteDashboardRespostaDTO() {
    }

    public FrequenciaClienteDashboardRespostaDTO(Integer idUsuario, String nomeCliente, Long quantidadeVisitas, java.time.LocalDateTime primeiraVisita, java.time.LocalDateTime ultimaVisita) {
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

    public java.time.LocalDateTime getPrimeiraVisita() { return primeiraVisita; }
    public void setPrimeiraVisita(java.time.LocalDateTime primeiraVisita) { this.primeiraVisita = primeiraVisita; }

    public java.time.LocalDateTime getUltimaVisita() { return ultimaVisita; }
    public void setUltimaVisita(java.time.LocalDateTime ultimaVisita) { this.ultimaVisita = ultimaVisita; }
}
