package com.hachi.api.Repository.dashboard;

import com.hachi.api.DTO.dashboard.TicketDiarioDashboardRespostaDTO;
import com.hachi.api.Mapper.DashboardMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class TicketDiarioDashboardRepository {
    private static final String SQL = "SELECT * FROM vw_dash_ticket_diario ORDER BY data_compra DESC";
    private static final Map<String, String> COLUNAS = Map.ofEntries(
            Map.entry("dataCompra", "data_compra"),
            Map.entry("quantidadeCompras", "quantidade_compras"),
            Map.entry("ticketMedio", "ticket_medio"),
            Map.entry("valorTotal", "valor_total")
    );

    private final DashboardFiltroRepositorySupport suporte;
    private final DashboardMapper mapeador;

    public TicketDiarioDashboardRepository(DashboardFiltroRepositorySupport suporte, DashboardMapper mapeador) {
        this.suporte = suporte;
        this.mapeador = mapeador;
    }

    public List<TicketDiarioDashboardRespostaDTO> buscar(Map<String, String> filtros) {
        return suporte.buscar(SQL, filtros, COLUNAS, mapeador::paraTicketDiario);
    }
}
