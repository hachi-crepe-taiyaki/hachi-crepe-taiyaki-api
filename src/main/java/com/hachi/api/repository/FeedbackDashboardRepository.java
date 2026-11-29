package com.hachi.api.Repository;

import com.hachi.api.Entity.FeedbackDashboard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.time.LocalDateTime;

public interface FeedbackDashboardRepository extends JpaRepository<FeedbackDashboard, Integer> {

    @Query("""
            SELECT e FROM FeedbackDashboard e WHERE (:idFeedback IS NULL OR e.idFeedback = :idFeedback)
              AND (:nota IS NULL OR e.nota = :nota)
              AND (:comentario IS NULL OR LOWER(e.comentario) LIKE LOWER(CONCAT('%', :comentario, '%')))
              AND (:dataHora IS NULL OR e.dataHora = :dataHora)
              AND (:idUsuario IS NULL OR e.idUsuario = :idUsuario)
              AND (:nomeCliente IS NULL OR LOWER(e.nomeCliente) LIKE LOWER(CONCAT('%', :nomeCliente, '%')))
            ORDER BY e.dataHora DESC
            """)
    List<FeedbackDashboard> buscarComFiltros(
            @Param("idFeedback") Integer idFeedback,
            @Param("nota") Integer nota,
            @Param("comentario") String comentario,
            @Param("dataHora") LocalDateTime dataHora,
            @Param("idUsuario") Integer idUsuario,
            @Param("nomeCliente") String nomeCliente
    );
}
