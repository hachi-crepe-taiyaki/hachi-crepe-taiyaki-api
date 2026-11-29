package com.hachi.api.Repository;

import com.hachi.api.Entity.NovoClienteDashboard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.time.LocalDateTime;
import java.time.LocalDate;

public interface NovoClienteDashboardRepository extends JpaRepository<NovoClienteDashboard, Integer> {

    @Query("""
            SELECT e FROM NovoClienteDashboard e WHERE (:idUsuario IS NULL OR e.idUsuario = :idUsuario)
              AND (:nome IS NULL OR LOWER(e.nome) LIKE LOWER(CONCAT('%', :nome, '%')))
              AND (:criadoEm IS NULL OR e.criadoEm = :criadoEm)
              AND (:dtNasc IS NULL OR e.dtNasc = :dtNasc)
              AND (:cidade IS NULL OR LOWER(e.cidade) = LOWER(:cidade))
              AND (:regiao IS NULL OR LOWER(e.regiao) = LOWER(:regiao))
            ORDER BY e.criadoEm DESC
            """)
    List<NovoClienteDashboard> buscarComFiltros(
            @Param("idUsuario") Integer idUsuario,
            @Param("nome") String nome,
            @Param("criadoEm") LocalDateTime criadoEm,
            @Param("dtNasc") LocalDate dtNasc,
            @Param("cidade") String cidade,
            @Param("regiao") String regiao
    );
}
