package com.hachi.api.Repository.dashboard;

import com.hachi.api.DTO.dashboard.OrigemClienteDashboardRespostaDTO;
import com.hachi.api.Mapper.DashboardMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class OrigemClientesDashboardRepository {
    private static final String SQL = "SELECT * FROM vw_dash_origem_clientes ORDER BY quantidade_clientes DESC";
    private static final Map<String, String> COLUNAS = Map.ofEntries(
            Map.entry("localidade", "localidade"),
            Map.entry("quantidadeClientes", "quantidade_clientes")
    );

    private final DashboardFiltroRepositorySupport suporte;
    private final DashboardMapper mapeador;

    public OrigemClientesDashboardRepository(DashboardFiltroRepositorySupport suporte, DashboardMapper mapeador) {
        this.suporte = suporte;
        this.mapeador = mapeador;
    }

    public List<OrigemClienteDashboardRespostaDTO> buscar(Map<String, String> filtros) {
        return suporte.buscar(SQL, filtros, COLUNAS, mapeador::paraOrigemCliente);
    }
}
