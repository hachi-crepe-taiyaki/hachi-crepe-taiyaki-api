package com.hachi.api.DTO.dashboard;

public class FeedbackDashboardRespostaDTO {
    private Integer idFeedback;
    private Integer nota;
    private String comentario;
    private java.time.LocalDateTime dataHora;
    private Integer idUsuario;
    private String nomeCliente;

    public FeedbackDashboardRespostaDTO() {
    }

    public FeedbackDashboardRespostaDTO(Integer idFeedback, Integer nota, String comentario, java.time.LocalDateTime dataHora, Integer idUsuario, String nomeCliente) {
        this.idFeedback = idFeedback;
        this.nota = nota;
        this.comentario = comentario;
        this.dataHora = dataHora;
        this.idUsuario = idUsuario;
        this.nomeCliente = nomeCliente;
    }

    public Integer getIdFeedback() { return idFeedback; }
    public void setIdFeedback(Integer idFeedback) { this.idFeedback = idFeedback; }

    public Integer getNota() { return nota; }
    public void setNota(Integer nota) { this.nota = nota; }

    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }

    public java.time.LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(java.time.LocalDateTime dataHora) { this.dataHora = dataHora; }

    public Integer getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Integer idUsuario) { this.idUsuario = idUsuario; }

    public String getNomeCliente() { return nomeCliente; }
    public void setNomeCliente(String nomeCliente) { this.nomeCliente = nomeCliente; }
}
