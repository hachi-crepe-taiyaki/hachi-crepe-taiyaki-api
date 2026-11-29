package com.hachi.api.Repository.dashboard;

import com.hachi.api.DTO.dashboard.PerfilClienteDashboardRespostaDTO;
import com.hachi.api.Mapper.DashboardMapper;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Map;

@Repository
public class PerfilClientesDashboardRepository {
    private static final String SQL = "SELECT * FROM vw_dash_perfil_clientes ORDER BY idUsuario";
    private static final Map<String, String> COLUNAS = Map.ofEntries(
        Map.entry("idUsuario", "idUsuario"),
        Map.entry("nome", "nome"),
        Map.entry("telefone", "telefone"),
        Map.entry("idade", "idade"),
        Map.entry("cidade", "cidade"),
        Map.entry("regiao", "regiao"),
        Map.entry("quantidadeVisitas", "quantidade_visitas"),
        Map.entry("valorTotalGasto", "valor_total_gasto"),
        Map.entry("ticketMedio", "ticket_medio"),
        Map.entry("ultimaCompra", "ultima_compra")
    );
    private final DashboardFiltroRepositorySupport suporte;
    private final DashboardMapper mapeador;
    public PerfilClientesDashboardRepository(DashboardFiltroRepositorySupport suporte, DashboardMapper mapeador) {
        this.suporte = suporte;
        this.mapeador = mapeador;
    }
    public List<PerfilClienteDashboardRespostaDTO> buscar(Map<String, String> filtros) {
        return suporte.buscar(SQL, filtros, COLUNAS, mapeador::paraPerfilCliente);
    }
}
