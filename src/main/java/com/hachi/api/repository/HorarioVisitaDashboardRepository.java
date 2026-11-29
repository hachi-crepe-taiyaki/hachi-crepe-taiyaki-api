package com.hachi.api.Repository;

import com.hachi.api.Entity.HorarioVisitaDashboard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

import com.hachi.api.Entity.HorarioVisitaDashboardId;

public interface HorarioVisitaDashboardRepository extends JpaRepository<HorarioVisitaDashboard, HorarioVisitaDashboardId> {

    @Query("""
            SELECT e FROM HorarioVisitaDashboard e WHERE (:diaSemana IS NULL OR e.diaSemana = :diaSemana)
              AND (:nomeDia IS NULL OR LOWER(e.nomeDia) LIKE LOWER(CONCAT('%', :nomeDia, '%')))
              AND (:hora IS NULL OR e.hora = :hora)
              AND (:quantidadeVisitas IS NULL OR e.quantidadeVisitas = :quantidadeVisitas)
            ORDER BY e.diaSemana ASC, e.hora ASC
            """)
    List<HorarioVisitaDashboard> buscarComFiltros(
            @Param("diaSemana") Integer diaSemana,
            @Param("nomeDia") String nomeDia,
            @Param("hora") Integer hora,
            @Param("quantidadeVisitas") Long quantidadeVisitas
    );
}
