package com.hachi.api.Repository;

import com.hachi.api.Entity.OrigemClienteDashboard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;


public interface OrigemClienteDashboardRepository extends JpaRepository<OrigemClienteDashboard, String> {

    @Query("""
            SELECT e FROM OrigemClienteDashboard e WHERE (:localidade IS NULL OR LOWER(e.localidade) LIKE LOWER(CONCAT('%', :localidade, '%')))
              AND (:quantidadeClientes IS NULL OR e.quantidadeClientes = :quantidadeClientes)
            ORDER BY e.quantidadeClientes DESC
            """)
    List<OrigemClienteDashboard> buscarComFiltros(
            @Param("localidade") String localidade,
            @Param("quantidadeClientes") Long quantidadeClientes
    );
}
