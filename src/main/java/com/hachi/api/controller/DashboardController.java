package com.hachi.api.controller;

import com.hachi.api.Entity.CompraDashboard;
import com.hachi.api.DTO.CompraDashboardRespostaDTO;
import com.hachi.api.Entity.FeedbackDashboard;
import com.hachi.api.DTO.FeedbackDashboardRespostaDTO;
import com.hachi.api.Entity.TicketDiarioDashboard;
import com.hachi.api.DTO.TicketDiarioDashboardRespostaDTO;
import com.hachi.api.Entity.NovoClienteDashboard;
import com.hachi.api.DTO.NovoClienteDashboardRespostaDTO;
import com.hachi.api.Entity.CartaoConcluidoDashboard;
import com.hachi.api.DTO.CartaoConcluidoDashboardRespostaDTO;
import com.hachi.api.Entity.FrequenciaClienteDashboard;
import com.hachi.api.DTO.FrequenciaClienteDashboardRespostaDTO;
import com.hachi.api.Entity.OrigemClienteDashboard;
import com.hachi.api.DTO.OrigemClienteDashboardRespostaDTO;
import com.hachi.api.Entity.HorarioVisitaDashboard;
import com.hachi.api.DTO.HorarioVisitaDashboardRespostaDTO;
import com.hachi.api.Entity.PerfilClienteDashboard;
import com.hachi.api.DTO.PerfilClienteDashboardRespostaDTO;
import com.hachi.api.Service.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.util.List;

@Tag(name = "Dashboard", description = "Consultas administrativas das métricas do programa de fidelidade.")
@RestController
@RequestMapping("/api/dashboard")
@PreAuthorize("hasRole('ADMIN')")
@SecurityRequirement(name = "cookieAuth")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @Operation(summary = "Listar compras", description = "Retorna registros que correspondem aos filtros opcionais. Campos textuais aceitam correspondência parcial sem diferenciar maiúsculas de minúsculas; campos numéricos e datas são exatos.")
    @GetMapping("/compras")
    public ResponseEntity<List<CompraDashboardRespostaDTO>> listarCompra(
            @RequestParam(required = false) Integer idResgate,
            @RequestParam(required = false) Integer idUsuario,
            @RequestParam(required = false) String nomeCliente,
            @RequestParam(required = false) Integer idCodigo,
            @RequestParam(required = false) BigDecimal valor,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataHora,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataCompra,
            @RequestParam(required = false) Integer diaSemana,
            @RequestParam(required = false) Integer hora) {
        return ResponseEntity.ok(dashboardService.listarCompra(
                idResgate,
                idUsuario,
                nomeCliente,
                idCodigo,
                valor,
                dataHora,
                dataCompra,
                diaSemana,
                hora
        ));
    }

    @Operation(summary = "Listar feedbacks", description = "Retorna registros que correspondem aos filtros opcionais. Campos textuais aceitam correspondência parcial sem diferenciar maiúsculas de minúsculas; campos numéricos e datas são exatos.")
    @GetMapping("/feedbacks")
    public ResponseEntity<List<FeedbackDashboardRespostaDTO>> listarFeedback(
            @RequestParam(required = false) Integer idFeedback,
            @RequestParam(required = false) Integer nota,
            @RequestParam(required = false) String comentario,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataHora,
            @RequestParam(required = false) Integer idUsuario,
            @RequestParam(required = false) String nomeCliente) {
        return ResponseEntity.ok(dashboardService.listarFeedback(
                idFeedback,
                nota,
                comentario,
                dataHora,
                idUsuario,
                nomeCliente
        ));
    }

    @Operation(summary = "Listar ticket diario", description = "Retorna registros que correspondem aos filtros opcionais. Campos textuais aceitam correspondência parcial sem diferenciar maiúsculas de minúsculas; campos numéricos e datas são exatos.")
    @GetMapping("/ticket-diario")
    public ResponseEntity<List<TicketDiarioDashboardRespostaDTO>> listarTicketDiario(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataCompra,
            @RequestParam(required = false) Long quantidadeCompras,
            @RequestParam(required = false) BigDecimal ticketMedio,
            @RequestParam(required = false) BigDecimal valorTotal) {
        return ResponseEntity.ok(dashboardService.listarTicketDiario(
                dataCompra,
                quantidadeCompras,
                ticketMedio,
                valorTotal
        ));
    }

    @Operation(summary = "Listar novos clientes", description = "Retorna registros que correspondem aos filtros opcionais. Campos textuais aceitam correspondência parcial sem diferenciar maiúsculas de minúsculas; campos numéricos e datas são exatos.")
    @GetMapping("/novos-clientes")
    public ResponseEntity<List<NovoClienteDashboardRespostaDTO>> listarNovoCliente(
            @RequestParam(required = false) Integer idUsuario,
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime criadoEm,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dtNasc,
            @RequestParam(required = false) String cidade,
            @RequestParam(required = false) String regiao) {
        return ResponseEntity.ok(dashboardService.listarNovoCliente(
                idUsuario,
                nome,
                criadoEm,
                dtNasc,
                cidade,
                regiao
        ));
    }

    @Operation(summary = "Listar cartoes concluidos", description = "Retorna registros que correspondem aos filtros opcionais. Campos textuais aceitam correspondência parcial sem diferenciar maiúsculas de minúsculas; campos numéricos e datas são exatos.")
    @GetMapping("/cartoes-concluidos")
    public ResponseEntity<List<CartaoConcluidoDashboardRespostaDTO>> listarCartaoConcluido(
            @RequestParam(required = false) Integer idConclusao,
            @RequestParam(required = false) Integer idUsuario,
            @RequestParam(required = false) String nomeCliente,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataConclusao) {
        return ResponseEntity.ok(dashboardService.listarCartaoConcluido(
                idConclusao,
                idUsuario,
                nomeCliente,
                dataConclusao
        ));
    }

    @Operation(summary = "Listar frequencia clientes", description = "Retorna registros que correspondem aos filtros opcionais. Campos textuais aceitam correspondência parcial sem diferenciar maiúsculas de minúsculas; campos numéricos e datas são exatos.")
    @GetMapping("/frequencia-clientes")
    public ResponseEntity<List<FrequenciaClienteDashboardRespostaDTO>> listarFrequenciaCliente(
            @RequestParam(required = false) Integer idUsuario,
            @RequestParam(required = false) String nomeCliente,
            @RequestParam(required = false) Long quantidadeVisitas,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime primeiraVisita,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime ultimaVisita) {
        return ResponseEntity.ok(dashboardService.listarFrequenciaCliente(
                idUsuario,
                nomeCliente,
                quantidadeVisitas,
                primeiraVisita,
                ultimaVisita
        ));
    }

    @Operation(summary = "Listar origem clientes", description = "Retorna registros que correspondem aos filtros opcionais. Campos textuais aceitam correspondência parcial sem diferenciar maiúsculas de minúsculas; campos numéricos e datas são exatos.")
    @GetMapping("/origem-clientes")
    public ResponseEntity<List<OrigemClienteDashboardRespostaDTO>> listarOrigemCliente(
            @RequestParam(required = false) String localidade,
            @RequestParam(required = false) Long quantidadeClientes) {
        return ResponseEntity.ok(dashboardService.listarOrigemCliente(
                localidade,
                quantidadeClientes
        ));
    }

    @Operation(summary = "Listar horarios visitas", description = "Retorna registros que correspondem aos filtros opcionais. Campos textuais aceitam correspondência parcial sem diferenciar maiúsculas de minúsculas; campos numéricos e datas são exatos.")
    @GetMapping("/horarios-visitas")
    public ResponseEntity<List<HorarioVisitaDashboardRespostaDTO>> listarHorarioVisita(
            @RequestParam(required = false) Integer diaSemana,
            @RequestParam(required = false) String nomeDia,
            @RequestParam(required = false) Integer hora,
            @RequestParam(required = false) Long quantidadeVisitas) {
        return ResponseEntity.ok(dashboardService.listarHorarioVisita(
                diaSemana,
                nomeDia,
                hora,
                quantidadeVisitas
        ));
    }

    @Operation(summary = "Listar perfil clientes", description = "Retorna registros que correspondem aos filtros opcionais. Campos textuais aceitam correspondência parcial sem diferenciar maiúsculas de minúsculas; campos numéricos e datas são exatos.")
    @GetMapping("/perfil-clientes")
    public ResponseEntity<List<PerfilClienteDashboardRespostaDTO>> listarPerfilCliente(
            @RequestParam(required = false) Integer idUsuario,
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) String telefone,
            @RequestParam(required = false) Integer idade,
            @RequestParam(required = false) String cidade,
            @RequestParam(required = false) String regiao,
            @RequestParam(required = false) Long quantidadeVisitas,
            @RequestParam(required = false) BigDecimal valorTotalGasto,
            @RequestParam(required = false) BigDecimal ticketMedio,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime ultimaCompra) {
        return ResponseEntity.ok(dashboardService.listarPerfilCliente(
                idUsuario,
                nome,
                telefone,
                idade,
                cidade,
                regiao,
                quantidadeVisitas,
                valorTotalGasto,
                ticketMedio,
                ultimaCompra
        ));
    }
}
