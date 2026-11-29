package com.hachi.api.Repository.dashboard;

import com.hachi.api.DTO.dashboard.FrequenciaClienteDashboardRespostaDTO;
import com.hachi.api.Mapper.DashboardMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class FrequenciaClientesDashboardRepository {
    private static final String SQL = "SELECT * FROM vw_dash_frequencia_clientes ORDER BY quantidade_visitas DESC";
    private static final Map<String, String> COLUNAS = Map.ofEntries(
            Map.entry("idUsuario", "idUsuario"),
            Map.entry("nomeCliente", "nomeCliente"),
            Map.entry("quantidadeVisitas", "quantidade_visitas"),
            Map.entry("primeiraVisita", "primeira_visita"),
            Map.entry("ultimaVisita", "ultima_visita")
    );

    private final DashboardFiltroRepositorySupport suporte;
    private final DashboardMapper mapeador;

    public FrequenciaClientesDashboardRepository(DashboardFiltroRepositorySupport suporte, DashboardMapper mapeador) {
        this.suporte = suporte;
        this.mapeador = mapeador;
    }

    public List<FrequenciaClienteDashboardRespostaDTO> buscar(Map<String, String> filtros) {
        return suporte.buscar(SQL, filtros, COLUNAS, mapeador::paraFrequenciaCliente);
    }
}
