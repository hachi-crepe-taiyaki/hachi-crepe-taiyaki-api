package com.hachi.api.Repository.dashboard;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Map;
import java.util.Set;

@Component
public class DashboardFiltroRepositorySupport {
    private static final Set<String> COLUNAS_TEXTO = Set.of(
            "nome", "nomeCliente", "comentario", "cidade", "regiao", "localidade", "telefone", "nomeDia",
            "dataHora", "criadoEm", "dataConclusao", "primeiraVisita", "ultimaVisita", "ultimaCompra"
    );
    private final NamedParameterJdbcTemplate jdbcTemplate;

    public DashboardFiltroRepositorySupport(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public <T> List<T> buscar(String sql, Map<String, String> filtros,
                              Map<String, String> colunasPermitidas, RowMapper<T> mapeador) {
        StringBuilder consulta = new StringBuilder(sql);
        int indiceOrdenacao = consulta.toString().toUpperCase().lastIndexOf(" ORDER BY ");
        String ordenacao = "";
        if (indiceOrdenacao >= 0) {
            ordenacao = consulta.substring(indiceOrdenacao);
            consulta.delete(indiceOrdenacao, consulta.length());
        }
        MapSqlParameterSource parametros = new MapSqlParameterSource();
        int indice = 0;

        if (filtros != null) {
            for (Map.Entry<String, String> filtro : filtros.entrySet()) {
                String valor = filtro.getValue();
                if (valor == null || valor.isBlank()) {
                    continue;
                }

                String coluna = colunasPermitidas.get(filtro.getKey());
                if (coluna == null) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                            "Filtro não suportado: " + filtro.getKey());
                }

                String parametro = "filtro" + indice++;
                consulta.append(consulta.indexOf(" WHERE ") >= 0 ? " AND " : " WHERE ");
                if (COLUNAS_TEXTO.contains(filtro.getKey())) {
                    consulta.append("LOWER(CAST(").append(coluna)
                            .append(" AS VARCHAR)) LIKE LOWER(:").append(parametro).append(")");
                    parametros.addValue(parametro, "%" + valor.trim() + "%");
                } else {
                    consulta.append("CAST(").append(coluna)
                            .append(" AS VARCHAR) = :").append(parametro);
                    parametros.addValue(parametro, valor.trim());
                }
            }
        }

        consulta.append(ordenacao);
        return jdbcTemplate.query(consulta.toString(), parametros, mapeador);
    }
}
