package com.hachi.api.Repository.dashboard;

import com.hachi.api.DTO.dashboard.FeedbackDashboardRespostaDTO;
import com.hachi.api.Mapper.DashboardMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class FeedbacksDashboardRepository {
    private static final String SQL = "SELECT * FROM vw_dash_feedbacks ORDER BY data_hora DESC";
    private static final Map<String, String> COLUNAS = Map.ofEntries(
            Map.entry("idFeedback", "idFeedback"),
            Map.entry("nota", "nota"),
            Map.entry("comentario", "comentario"),
            Map.entry("dataHora", "data_hora"),
            Map.entry("idUsuario", "idUsuario"),
            Map.entry("nomeCliente", "nomeCliente")
    );

    private final DashboardFiltroRepositorySupport suporte;
    private final DashboardMapper mapeador;

    public FeedbacksDashboardRepository(DashboardFiltroRepositorySupport suporte, DashboardMapper mapeador) {
        this.suporte = suporte;
        this.mapeador = mapeador;
    }

    public List<FeedbackDashboardRespostaDTO> buscar(Map<String, String> filtros) {
        return suporte.buscar(SQL, filtros, COLUNAS, mapeador::paraFeedback);
    }
}
