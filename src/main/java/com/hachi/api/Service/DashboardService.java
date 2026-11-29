package com.hachi.api.Service;

import com.hachi.api.DTO.dashboard.*;
import com.hachi.api.Repository.dashboard.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Map;

@Service
@Transactional(readOnly = true)
public class DashboardService {
    private final ComprasDashboardRepository comprasRepositorio;
    private final FeedbacksDashboardRepository feedbacksRepositorio;
    private final TicketDiarioDashboardRepository ticketDiarioRepositorio;
    private final NovosClientesDashboardRepository novosClientesRepositorio;
    private final CartoesConcluidosDashboardRepository cartoesConcluidosRepositorio;
    private final FrequenciaClientesDashboardRepository frequenciaClientesRepositorio;
    private final OrigemClientesDashboardRepository origemClientesRepositorio;
    private final HorariosVisitasDashboardRepository horariosVisitasRepositorio;
    private final PerfilClientesDashboardRepository perfilClientesRepositorio;

    public DashboardService(ComprasDashboardRepository comprasRepositorio,
                            FeedbacksDashboardRepository feedbacksRepositorio,
                            TicketDiarioDashboardRepository ticketDiarioRepositorio,
                            NovosClientesDashboardRepository novosClientesRepositorio,
                            CartoesConcluidosDashboardRepository cartoesConcluidosRepositorio,
                            FrequenciaClientesDashboardRepository frequenciaClientesRepositorio,
                            OrigemClientesDashboardRepository origemClientesRepositorio,
                            HorariosVisitasDashboardRepository horariosVisitasRepositorio,
                            PerfilClientesDashboardRepository perfilClientesRepositorio) {
        this.comprasRepositorio = comprasRepositorio;
        this.feedbacksRepositorio = feedbacksRepositorio;
        this.ticketDiarioRepositorio = ticketDiarioRepositorio;
        this.novosClientesRepositorio = novosClientesRepositorio;
        this.cartoesConcluidosRepositorio = cartoesConcluidosRepositorio;
        this.frequenciaClientesRepositorio = frequenciaClientesRepositorio;
        this.origemClientesRepositorio = origemClientesRepositorio;
        this.horariosVisitasRepositorio = horariosVisitasRepositorio;
        this.perfilClientesRepositorio = perfilClientesRepositorio;
    }

    public List<CompraDashboardRespostaDTO> listarCompras(Map<String, String> filtros) { return comprasRepositorio.buscar(filtros); }
    public List<FeedbackDashboardRespostaDTO> listarFeedbacks(Map<String, String> filtros) { return feedbacksRepositorio.buscar(filtros); }
    public List<TicketDiarioDashboardRespostaDTO> listarTicketDiario(Map<String, String> filtros) { return ticketDiarioRepositorio.buscar(filtros); }
    public List<NovoClienteDashboardRespostaDTO> listarNovosClientes(Map<String, String> filtros) { return novosClientesRepositorio.buscar(filtros); }
    public List<CartaoConcluidoDashboardRespostaDTO> listarCartoesConcluidos(Map<String, String> filtros) { return cartoesConcluidosRepositorio.buscar(filtros); }
    public List<FrequenciaClienteDashboardRespostaDTO> listarFrequenciaClientes(Map<String, String> filtros) { return frequenciaClientesRepositorio.buscar(filtros); }
    public List<OrigemClienteDashboardRespostaDTO> listarOrigemClientes(Map<String, String> filtros) { return origemClientesRepositorio.buscar(filtros); }
    public List<HorarioVisitaDashboardRespostaDTO> listarHorariosVisitas(Map<String, String> filtros) { return horariosVisitasRepositorio.buscar(filtros); }
    public List<PerfilClienteDashboardRespostaDTO> listarPerfilClientes(Map<String, String> filtros) { return perfilClientesRepositorio.buscar(filtros); }
}