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

    @Operation(summary = "Listar compras", description = "Todos os campos podem ser usados como filtros opcionais. Campos textuais fazem busca parcial e sem distinção entre maiúsculas e minúsculas.")
    @GetMapping("/compras")
    public ResponseEntity<List<CompraDashboardRespostaDTO>> listarCompra(@ModelAttribute CompraDashboard filtro) {
        return ResponseEntity.ok(dashboardService.listarCompra(filtro));
    }

    @Operation(summary = "Listar feedbacks", description = "Todos os campos podem ser usados como filtros opcionais. Campos textuais fazem busca parcial e sem distinção entre maiúsculas e minúsculas.")
    @GetMapping("/feedbacks")
    public ResponseEntity<List<FeedbackDashboardRespostaDTO>> listarFeedback(@ModelAttribute FeedbackDashboard filtro) {
        return ResponseEntity.ok(dashboardService.listarFeedback(filtro));
    }

    @Operation(summary = "Listar ticket diario", description = "Todos os campos podem ser usados como filtros opcionais. Campos textuais fazem busca parcial e sem distinção entre maiúsculas e minúsculas.")
    @GetMapping("/ticket-diario")
    public ResponseEntity<List<TicketDiarioDashboardRespostaDTO>> listarTicketDiario(@ModelAttribute TicketDiarioDashboard filtro) {
        return ResponseEntity.ok(dashboardService.listarTicketDiario(filtro));
    }

    @Operation(summary = "Listar novos clientes", description = "Todos os campos podem ser usados como filtros opcionais. Campos textuais fazem busca parcial e sem distinção entre maiúsculas e minúsculas.")
    @GetMapping("/novos-clientes")
    public ResponseEntity<List<NovoClienteDashboardRespostaDTO>> listarNovoCliente(@ModelAttribute NovoClienteDashboard filtro) {
        return ResponseEntity.ok(dashboardService.listarNovoCliente(filtro));
    }

    @Operation(summary = "Listar cartoes concluidos", description = "Todos os campos podem ser usados como filtros opcionais. Campos textuais fazem busca parcial e sem distinção entre maiúsculas e minúsculas.")
    @GetMapping("/cartoes-concluidos")
    public ResponseEntity<List<CartaoConcluidoDashboardRespostaDTO>> listarCartaoConcluido(@ModelAttribute CartaoConcluidoDashboard filtro) {
        return ResponseEntity.ok(dashboardService.listarCartaoConcluido(filtro));
    }

    @Operation(summary = "Listar frequencia clientes", description = "Todos os campos podem ser usados como filtros opcionais. Campos textuais fazem busca parcial e sem distinção entre maiúsculas e minúsculas.")
    @GetMapping("/frequencia-clientes")
    public ResponseEntity<List<FrequenciaClienteDashboardRespostaDTO>> listarFrequenciaCliente(@ModelAttribute FrequenciaClienteDashboard filtro) {
        return ResponseEntity.ok(dashboardService.listarFrequenciaCliente(filtro));
    }

    @Operation(summary = "Listar origem clientes", description = "Todos os campos podem ser usados como filtros opcionais. Campos textuais fazem busca parcial e sem distinção entre maiúsculas e minúsculas.")
    @GetMapping("/origem-clientes")
    public ResponseEntity<List<OrigemClienteDashboardRespostaDTO>> listarOrigemCliente(@ModelAttribute OrigemClienteDashboard filtro) {
        return ResponseEntity.ok(dashboardService.listarOrigemCliente(filtro));
    }

    @Operation(summary = "Listar horarios visitas", description = "Todos os campos podem ser usados como filtros opcionais. Campos textuais fazem busca parcial e sem distinção entre maiúsculas e minúsculas.")
    @GetMapping("/horarios-visitas")
    public ResponseEntity<List<HorarioVisitaDashboardRespostaDTO>> listarHorarioVisita(@ModelAttribute HorarioVisitaDashboard filtro) {
        return ResponseEntity.ok(dashboardService.listarHorarioVisita(filtro));
    }

    @Operation(summary = "Listar perfil clientes", description = "Todos os campos podem ser usados como filtros opcionais. Campos textuais fazem busca parcial e sem distinção entre maiúsculas e minúsculas.")
    @GetMapping("/perfil-clientes")
    public ResponseEntity<List<PerfilClienteDashboardRespostaDTO>> listarPerfilCliente(@ModelAttribute PerfilClienteDashboard filtro) {
        return ResponseEntity.ok(dashboardService.listarPerfilCliente(filtro));
    }
}
