package com.hachi.api.controller;

import com.hachi.api.DTO.dashboard.*;
import com.hachi.api.Service.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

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

    @Operation(summary = "Listar compras", description = "Aceita filtros opcionais por todas as colunas de vw_dash_compras.")
    @GetMapping("/compras")
    public ResponseEntity<List<CompraDashboardRespostaDTO>> listarCompras(@RequestParam Map<String, String> filtros) {
        return ResponseEntity.ok(dashboardService.listarCompras(filtros));
    }

    @Operation(summary = "Listar feedbacks", description = "Aceita filtros opcionais por todas as colunas de vw_dash_feedbacks.")
    @GetMapping("/feedbacks")
    public ResponseEntity<List<FeedbackDashboardRespostaDTO>> listarFeedbacks(@RequestParam Map<String, String> filtros) {
        return ResponseEntity.ok(dashboardService.listarFeedbacks(filtros));
    }

    @Operation(summary = "Listar ticket diário", description = "Aceita filtros opcionais por todas as colunas de vw_dash_ticket_diario.")
    @GetMapping("/ticket-diario")
    public ResponseEntity<List<TicketDiarioDashboardRespostaDTO>> listarTicketDiario(@RequestParam Map<String, String> filtros) {
        return ResponseEntity.ok(dashboardService.listarTicketDiario(filtros));
    }

    @Operation(summary = "Listar novos clientes", description = "Aceita filtros opcionais por todas as colunas de vw_dash_novos_clientes.")
    @GetMapping("/novos-clientes")
    public ResponseEntity<List<NovoClienteDashboardRespostaDTO>> listarNovosClientes(@RequestParam Map<String, String> filtros) {
        return ResponseEntity.ok(dashboardService.listarNovosClientes(filtros));
    }

    @Operation(summary = "Listar cartões concluídos", description = "Cada linha representa um resgate registrado em resgate_item.")
    @GetMapping("/cartoes-concluidos")
    public ResponseEntity<List<CartaoConcluidoDashboardRespostaDTO>> listarCartoesConcluidos(@RequestParam Map<String, String> filtros) {
        return ResponseEntity.ok(dashboardService.listarCartoesConcluidos(filtros));
    }

    @Operation(summary = "Listar frequência de clientes", description = "Aceita filtros opcionais por todas as colunas de vw_dash_frequencia_clientes.")
    @GetMapping("/frequencia-clientes")
    public ResponseEntity<List<FrequenciaClienteDashboardRespostaDTO>> listarFrequenciaClientes(@RequestParam Map<String, String> filtros) {
        return ResponseEntity.ok(dashboardService.listarFrequenciaClientes(filtros));
    }

    @Operation(summary = "Listar origem dos clientes", description = "Aceita filtros opcionais por todas as colunas de vw_dash_origem_clientes.")
    @GetMapping("/origem-clientes")
    public ResponseEntity<List<OrigemClienteDashboardRespostaDTO>> listarOrigemClientes(@RequestParam Map<String, String> filtros) {
        return ResponseEntity.ok(dashboardService.listarOrigemClientes(filtros));
    }

    @Operation(summary = "Listar horários de visita", description = "Aceita filtros opcionais por todas as colunas de vw_dash_horarios_visitas.")
    @GetMapping("/horarios-visitas")
    public ResponseEntity<List<HorarioVisitaDashboardRespostaDTO>> listarHorariosVisitas(@RequestParam Map<String, String> filtros) {
        return ResponseEntity.ok(dashboardService.listarHorariosVisitas(filtros));
    }

    @Operation(summary = "Listar perfil dos clientes", description = "Aceita filtros opcionais por todas as colunas de vw_dash_perfil_clientes.")
    @GetMapping("/perfil-clientes")
    public ResponseEntity<List<PerfilClienteDashboardRespostaDTO>> listarPerfilClientes(@RequestParam Map<String, String> filtros) {
        return ResponseEntity.ok(dashboardService.listarPerfilClientes(filtros));
    }
}