package com.hachi.api.Repository;

import com.hachi.api.Entity.TicketDiarioDashboard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.time.LocalDate;
import java.math.BigDecimal;

public interface TicketDiarioDashboardRepository extends JpaRepository<TicketDiarioDashboard, LocalDate> {

    @Query("""
            SELECT e FROM TicketDiarioDashboard e WHERE (:dataCompra IS NULL OR e.dataCompra = :dataCompra)
              AND (:quantidadeCompras IS NULL OR e.quantidadeCompras = :quantidadeCompras)
              AND (:ticketMedio IS NULL OR e.ticketMedio = :ticketMedio)
              AND (:valorTotal IS NULL OR e.valorTotal = :valorTotal)
            ORDER BY e.dataCompra ASC
            """)
    List<TicketDiarioDashboard> buscarComFiltros(
            @Param("dataCompra") LocalDate dataCompra,
            @Param("quantidadeCompras") Long quantidadeCompras,
            @Param("ticketMedio") BigDecimal ticketMedio,
            @Param("valorTotal") BigDecimal valorTotal
    );
}
