package com.hachi.api.Repository;

import com.hachi.api.Entity.PerfilClienteDashboard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface PerfilClienteDashboardRepository extends JpaRepository<PerfilClienteDashboard, Integer> {

    @Query("""
            SELECT e FROM PerfilClienteDashboard e WHERE (:idUsuario IS NULL OR e.idUsuario = :idUsuario)
              AND (:nome IS NULL OR LOWER(e.nome) LIKE LOWER(CONCAT('%', :nome, '%')))
              AND (:telefone IS NULL OR LOWER(e.telefone) LIKE LOWER(CONCAT('%', :telefone, '%')))
              AND (:idade IS NULL OR e.idade = :idade)
              AND (:cidade IS NULL OR LOWER(e.cidade) = LOWER(:cidade))
              AND (:regiao IS NULL OR LOWER(e.regiao) = LOWER(:regiao))
              AND (:quantidadeVisitas IS NULL OR e.quantidadeVisitas = :quantidadeVisitas)
              AND (:valorTotalGasto IS NULL OR e.valorTotalGasto = :valorTotalGasto)
              AND (:ticketMedio IS NULL OR e.ticketMedio = :ticketMedio)
              AND (:ultimaCompra IS NULL OR e.ultimaCompra = :ultimaCompra)
            ORDER BY e.nome ASC
            """)
    List<PerfilClienteDashboard> buscarComFiltros(
            @Param("idUsuario") Integer idUsuario,
            @Param("nome") String nome,
            @Param("telefone") String telefone,
            @Param("idade") Integer idade,
            @Param("cidade") String cidade,
            @Param("regiao") String regiao,
            @Param("quantidadeVisitas") Long quantidadeVisitas,
            @Param("valorTotalGasto") BigDecimal valorTotalGasto,
            @Param("ticketMedio") BigDecimal ticketMedio,
            @Param("ultimaCompra") LocalDateTime ultimaCompra
    );
}
