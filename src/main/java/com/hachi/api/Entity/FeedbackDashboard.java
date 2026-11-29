package com.hachi.api.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "vw_dash_feedbacks")
public class FeedbackDashboard {

    @Id
    @Column(name = "idFeedback")
    private Integer idFeedback;

    @Column(name = "nota")
    private Integer nota;

    @Column(name = "comentario")
    private String comentario;

    @Column(name = "data_hora")
    private LocalDateTime dataHora;

    @Column(name = "idUsuario")
    private Integer idUsuario;

    @Column(name = "nomeCliente")
    private String nomeCliente;

    public FeedbackDashboard() {
    }

    public Integer getIdFeedback() { return idFeedback; }

    public void setIdFeedback(Integer idFeedback) { this.idFeedback = idFeedback; }

    public Integer getNota() { return nota; }

    public void setNota(Integer nota) { this.nota = nota; }

    public String getComentario() { return comentario; }

    public void setComentario(String comentario) { this.comentario = comentario; }

    public LocalDateTime getDataHora() { return dataHora; }

    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }

    public Integer getIdUsuario() { return idUsuario; }

    public void setIdUsuario(Integer idUsuario) { this.idUsuario = idUsuario; }

    public String getNomeCliente() { return nomeCliente; }

    public void setNomeCliente(String nomeCliente) { this.nomeCliente = nomeCliente; }
}
