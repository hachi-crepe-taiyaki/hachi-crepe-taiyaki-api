package com.hachi.api.Repository;

import com.hachi.api.Entity.CartaoConcluidoDashboard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.time.LocalDateTime;

public interface CartaoConcluidoDashboardRepository extends JpaRepository<CartaoConcluidoDashboard, Integer> {

    @Query("""
            SELECT e FROM CartaoConcluidoDashboard e WHERE (:idConclusao IS NULL OR e.idConclusao = :idConclusao)
              AND (:idUsuario IS NULL OR e.idUsuario = :idUsuario)
              AND (:nomeCliente IS NULL OR LOWER(e.nomeCliente) LIKE LOWER(CONCAT('%', :nomeCliente, '%')))
              AND (:dataConclusao IS NULL OR e.dataConclusao = :dataConclusao)
            ORDER BY e.dataConclusao DESC
            """)
    List<CartaoConcluidoDashboard> buscarComFiltros(
            @Param("idConclusao") Integer idConclusao,
            @Param("idUsuario") Integer idUsuario,
            @Param("nomeCliente") String nomeCliente,
            @Param("dataConclusao") LocalDateTime dataConclusao
    );
}
