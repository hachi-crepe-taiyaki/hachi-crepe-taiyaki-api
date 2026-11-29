package com.hachi.api.Repository.dashboard;

import com.hachi.api.DTO.dashboard.NovoClienteDashboardRespostaDTO;
import com.hachi.api.Mapper.DashboardMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class NovosClientesDashboardRepository {
    private static final String SQL = "SELECT * FROM vw_dash_novos_clientes ORDER BY criado_em DESC";
    private static final Map<String, String> COLUNAS = Map.ofEntries(
            Map.entry("idUsuario", "idUsuario"),
            Map.entry("nome", "nome"),
            Map.entry("criadoEm", "criado_em"),
            Map.entry("dtNasc", "dt_nasc"),
            Map.entry("cidade", "cidade"),
            Map.entry("regiao", "regiao")
    );

    private final DashboardFiltroRepositorySupport suporte;
    private final DashboardMapper mapeador;

    public NovosClientesDashboardRepository(DashboardFiltroRepositorySupport suporte, DashboardMapper mapeador) {
        this.suporte = suporte;
        this.mapeador = mapeador;
    }

    public List<NovoClienteDashboardRespostaDTO> buscar(Map<String, String> filtros) {
        return suporte.buscar(SQL, filtros, COLUNAS, mapeador::paraNovoCliente);
    }
}
