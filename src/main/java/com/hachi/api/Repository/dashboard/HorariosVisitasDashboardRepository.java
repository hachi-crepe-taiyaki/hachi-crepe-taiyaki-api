package com.hachi.api.Repository.dashboard;

import com.hachi.api.DTO.dashboard.HorarioVisitaDashboardRespostaDTO;
import com.hachi.api.Mapper.DashboardMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class HorariosVisitasDashboardRepository {
    private static final String SQL = "SELECT * FROM vw_dash_horarios_visitas ORDER BY dia_semana,hora";
    private static final Map<String, String> COLUNAS = Map.ofEntries(
            Map.entry("diaSemana", "dia_semana"),
            Map.entry("nomeDia", "nome_dia"),
            Map.entry("hora", "hora"),
            Map.entry("quantidadeVisitas", "quantidade_visitas")
    );

    private final DashboardFiltroRepositorySupport suporte;
    private final DashboardMapper mapeador;

    public HorariosVisitasDashboardRepository(DashboardFiltroRepositorySupport suporte, DashboardMapper mapeador) {
        this.suporte = suporte;
        this.mapeador = mapeador;
    }

    public List<HorarioVisitaDashboardRespostaDTO> buscar(Map<String, String> filtros) {
        return suporte.buscar(SQL, filtros, COLUNAS, mapeador::paraHorarioVisita);
    }
}
