package com.hachi.api.Repository.dashboard;

import com.hachi.api.DTO.dashboard.CompraDashboardRespostaDTO;
import com.hachi.api.Mapper.DashboardMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class ComprasDashboardRepository {
    private static final String SQL = "SELECT * FROM vw_dash_compras ORDER BY data_hora DESC";
    private static final Map<String, String> COLUNAS = Map.ofEntries(
            Map.entry("idResgate", "idResgate"),
            Map.entry("idUsuario", "idUsuario"),
            Map.entry("nomeCliente", "nomeCliente"),
            Map.entry("idCodigo", "idCodigo"),
            Map.entry("valor", "valor"),
            Map.entry("dataHora", "data_hora"),
            Map.entry("dataCompra", "data_compra"),
            Map.entry("diaSemana", "dia_semana"),
            Map.entry("hora", "hora")
    );

    private final DashboardFiltroRepositorySupport suporte;
    private final DashboardMapper mapeador;

    public ComprasDashboardRepository(DashboardFiltroRepositorySupport suporte, DashboardMapper mapeador) {
        this.suporte = suporte;
        this.mapeador = mapeador;
    }

    public List<CompraDashboardRespostaDTO> buscar(Map<String, String> filtros) {
        return suporte.buscar(SQL, filtros, COLUNAS, mapeador::paraCompra);
    }
}
