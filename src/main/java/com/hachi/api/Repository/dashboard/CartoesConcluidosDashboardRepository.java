package com.hachi.api.Repository.dashboard;

import com.hachi.api.DTO.dashboard.CartaoConcluidoDashboardRespostaDTO;
import com.hachi.api.Mapper.DashboardMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class CartoesConcluidosDashboardRepository {
    private static final String SQL = "SELECT * FROM vw_dash_cartoes_concluidos ORDER BY data_conclusao DESC";
    private static final Map<String, String> COLUNAS = Map.ofEntries(
            Map.entry("idConclusao", "idConclusao"),
            Map.entry("idUsuario", "idUsuario"),
            Map.entry("nomeCliente", "nomeCliente"),
            Map.entry("dataConclusao", "data_conclusao")
    );

    private final DashboardFiltroRepositorySupport suporte;
    private final DashboardMapper mapeador;

    public CartoesConcluidosDashboardRepository(DashboardFiltroRepositorySupport suporte, DashboardMapper mapeador) {
        this.suporte = suporte;
        this.mapeador = mapeador;
    }

    public List<CartaoConcluidoDashboardRespostaDTO> buscar(Map<String, String> filtros) {
        return suporte.buscar(SQL, filtros, COLUNAS, mapeador::paraCartaoConcluido);
    }
}
