package com.hachi.api.Mapper;

import com.hachi.api.DTO.dashboard.*;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Date;

@Component
public class DashboardMapper {

    public CompraDashboardRespostaDTO paraCompra(ResultSet rs, int linha) throws SQLException {
        return new CompraDashboardRespostaDTO(rs.getInt("idResgate"), rs.getInt("idUsuario"),
                rs.getString("nomeCliente"), rs.getInt("idCodigo"), rs.getBigDecimal("valor"),
                dataHora(rs, "data_hora"), data(rs, "data_compra"),
                rs.getInt("dia_semana"), rs.getInt("hora"));
    }

    public FeedbackDashboardRespostaDTO paraFeedback(ResultSet rs, int linha) throws SQLException {
        return new FeedbackDashboardRespostaDTO(rs.getInt("idFeedback"), rs.getInt("nota"),
                rs.getString("comentario"), dataHora(rs, "data_hora"),
                rs.getInt("idUsuario"), rs.getString("nomeCliente"));
    }

    public TicketDiarioDashboardRespostaDTO paraTicketDiario(ResultSet rs, int linha) throws SQLException {
        return new TicketDiarioDashboardRespostaDTO(data(rs, "data_compra"),
                rs.getLong("quantidade_compras"), rs.getBigDecimal("ticket_medio"),
                rs.getBigDecimal("valor_total"));
    }

    public NovoClienteDashboardRespostaDTO paraNovoCliente(ResultSet rs, int linha) throws SQLException {
        return new NovoClienteDashboardRespostaDTO(rs.getInt("idUsuario"), rs.getString("nome"),
                dataHora(rs, "criado_em"), data(rs, "dt_nasc"), rs.getString("cidade"),
                rs.getString("regiao"));
    }

    public CartaoConcluidoDashboardRespostaDTO paraCartaoConcluido(ResultSet rs, int linha) throws SQLException {
        return new CartaoConcluidoDashboardRespostaDTO(rs.getInt("idConclusao"),
                rs.getInt("idUsuario"), rs.getString("nomeCliente"), dataHora(rs, "data_conclusao"));
    }

    public FrequenciaClienteDashboardRespostaDTO paraFrequenciaCliente(ResultSet rs, int linha) throws SQLException {
        return new FrequenciaClienteDashboardRespostaDTO(rs.getInt("idUsuario"),
                rs.getString("nomeCliente"), rs.getLong("quantidade_visitas"),
                dataHora(rs, "primeira_visita"), dataHora(rs, "ultima_visita"));
    }

    public OrigemClienteDashboardRespostaDTO paraOrigemCliente(ResultSet rs, int linha) throws SQLException {
        return new OrigemClienteDashboardRespostaDTO(rs.getString("localidade"),
                rs.getLong("quantidade_clientes"));
    }

    public HorarioVisitaDashboardRespostaDTO paraHorarioVisita(ResultSet rs, int linha) throws SQLException {
        return new HorarioVisitaDashboardRespostaDTO(rs.getInt("dia_semana"),
                rs.getString("nome_dia"), rs.getInt("hora"), rs.getLong("quantidade_visitas"));
    }

    public PerfilClienteDashboardRespostaDTO paraPerfilCliente(ResultSet rs, int linha) throws SQLException {
        Integer idade = rs.getObject("idade") == null ? null : rs.getInt("idade");
        return new PerfilClienteDashboardRespostaDTO(rs.getInt("idUsuario"), rs.getString("nome"),
                rs.getString("telefone"), idade, rs.getString("cidade"),
                rs.getString("regiao"), rs.getLong("quantidade_visitas"),
                rs.getBigDecimal("valor_total_gasto"), rs.getBigDecimal("ticket_medio"),
                dataHora(rs, "ultima_compra"));
    }

    private java.time.LocalDateTime dataHora(ResultSet rs, String coluna) throws SQLException {
        Timestamp valor = rs.getTimestamp(coluna);
        return valor == null ? null : valor.toLocalDateTime();
    }

    private java.time.LocalDate data(ResultSet rs, String coluna) throws SQLException {
        Date valor = rs.getDate(coluna);
        return valor == null ? null : valor.toLocalDate();
    }
}
