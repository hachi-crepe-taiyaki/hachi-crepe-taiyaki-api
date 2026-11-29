package com.hachi.api.Repository;

import com.hachi.api.Entity.CompraDashboard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDate;

public interface CompraDashboardRepository extends JpaRepository<CompraDashboard, Integer> {

    @Query("""
            SELECT e FROM CompraDashboard e WHERE (:idResgate IS NULL OR e.idResgate = :idResgate)
              AND (:idUsuario IS NULL OR e.idUsuario = :idUsuario)
              AND (:nomeCliente IS NULL OR LOWER(e.nomeCliente) LIKE LOWER(CONCAT('%', :nomeCliente, '%')))
              AND (:idCodigo IS NULL OR e.idCodigo = :idCodigo)
              AND (:valor IS NULL OR e.valor = :valor)
              AND (:dataHora IS NULL OR e.dataHora = :dataHora)
              AND (:dataCompra IS NULL OR e.dataCompra = :dataCompra)
              AND (:diaSemana IS NULL OR e.diaSemana = :diaSemana)
              AND (:hora IS NULL OR e.hora = :hora)
            ORDER BY e.dataHora DESC
            """)
    List<CompraDashboard> buscarComFiltros(
            @Param("idResgate") Integer idResgate,
            @Param("idUsuario") Integer idUsuario,
            @Param("nomeCliente") String nomeCliente,
            @Param("idCodigo") Integer idCodigo,
            @Param("valor") BigDecimal valor,
            @Param("dataHora") LocalDateTime dataHora,
            @Param("dataCompra") LocalDate dataCompra,
            @Param("diaSemana") Integer diaSemana,
            @Param("hora") Integer hora
    );
}
