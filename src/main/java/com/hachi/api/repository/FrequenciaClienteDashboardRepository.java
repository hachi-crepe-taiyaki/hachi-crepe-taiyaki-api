package com.hachi.api.Repository;

import com.hachi.api.Entity.FrequenciaClienteDashboard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.time.LocalDateTime;

public interface FrequenciaClienteDashboardRepository extends JpaRepository<FrequenciaClienteDashboard, Integer> {

    @Query("""
            SELECT e FROM FrequenciaClienteDashboard e WHERE (:idUsuario IS NULL OR e.idUsuario = :idUsuario)
              AND (:nomeCliente IS NULL OR LOWER(e.nomeCliente) LIKE LOWER(CONCAT('%', :nomeCliente, '%')))
              AND (:quantidadeVisitas IS NULL OR e.quantidadeVisitas = :quantidadeVisitas)
              AND (:primeiraVisita IS NULL OR e.primeiraVisita = :primeiraVisita)
              AND (:ultimaVisita IS NULL OR e.ultimaVisita = :ultimaVisita)
            ORDER BY e.quantidadeVisitas DESC
            """)
    List<FrequenciaClienteDashboard> buscarComFiltros(
            @Param("idUsuario") Integer idUsuario,
            @Param("nomeCliente") String nomeCliente,
            @Param("quantidadeVisitas") Long quantidadeVisitas,
            @Param("primeiraVisita") LocalDateTime primeiraVisita,
            @Param("ultimaVisita") LocalDateTime ultimaVisita
    );
}
