package com.hachi.api.Service;

import com.hachi.api.Entity.CompraDashboard;
import com.hachi.api.Repository.CompraDashboardRepository;
import com.hachi.api.DTO.CompraDashboardRespostaDTO;
import com.hachi.api.Entity.FeedbackDashboard;
import com.hachi.api.Repository.FeedbackDashboardRepository;
import com.hachi.api.DTO.FeedbackDashboardRespostaDTO;
import com.hachi.api.Entity.TicketDiarioDashboard;
import com.hachi.api.Repository.TicketDiarioDashboardRepository;
import com.hachi.api.DTO.TicketDiarioDashboardRespostaDTO;
import com.hachi.api.Entity.NovoClienteDashboard;
import com.hachi.api.Repository.NovoClienteDashboardRepository;
import com.hachi.api.DTO.NovoClienteDashboardRespostaDTO;
import com.hachi.api.Entity.CartaoConcluidoDashboard;
import com.hachi.api.Repository.CartaoConcluidoDashboardRepository;
import com.hachi.api.DTO.CartaoConcluidoDashboardRespostaDTO;
import com.hachi.api.Entity.FrequenciaClienteDashboard;
import com.hachi.api.Repository.FrequenciaClienteDashboardRepository;
import com.hachi.api.DTO.FrequenciaClienteDashboardRespostaDTO;
import com.hachi.api.Entity.OrigemClienteDashboard;
import com.hachi.api.Repository.OrigemClienteDashboardRepository;
import com.hachi.api.DTO.OrigemClienteDashboardRespostaDTO;
import com.hachi.api.Entity.HorarioVisitaDashboard;
import com.hachi.api.Repository.HorarioVisitaDashboardRepository;
import com.hachi.api.DTO.HorarioVisitaDashboardRespostaDTO;
import com.hachi.api.Entity.PerfilClienteDashboard;
import com.hachi.api.Repository.PerfilClienteDashboardRepository;
import com.hachi.api.DTO.PerfilClienteDashboardRespostaDTO;
import com.hachi.api.Mapper.DashboardMapper;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class DashboardService {

    private static final ExampleMatcher FILTRO = ExampleMatcher.matchingAll()
            .withIgnoreNullValues()
            .withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING)
            .withIgnoreCase();

    private final CompraDashboardRepository compraRepositorio;
    private final FeedbackDashboardRepository feedbackRepositorio;
    private final TicketDiarioDashboardRepository ticketDiarioRepositorio;
    private final NovoClienteDashboardRepository novoClienteRepositorio;
    private final CartaoConcluidoDashboardRepository cartaoConcluidoRepositorio;
    private final FrequenciaClienteDashboardRepository frequenciaClienteRepositorio;
    private final OrigemClienteDashboardRepository origemClienteRepositorio;
    private final HorarioVisitaDashboardRepository horarioVisitaRepositorio;
    private final PerfilClienteDashboardRepository perfilClienteRepositorio;
    private final DashboardMapper dashboardMapper;

    public DashboardService(
            CompraDashboardRepository compraRepositorio,
            FeedbackDashboardRepository feedbackRepositorio,
            TicketDiarioDashboardRepository ticketDiarioRepositorio,
            NovoClienteDashboardRepository novoClienteRepositorio,
            CartaoConcluidoDashboardRepository cartaoConcluidoRepositorio,
            FrequenciaClienteDashboardRepository frequenciaClienteRepositorio,
            OrigemClienteDashboardRepository origemClienteRepositorio,
            HorarioVisitaDashboardRepository horarioVisitaRepositorio,
            PerfilClienteDashboardRepository perfilClienteRepositorio,
            DashboardMapper dashboardMapper) {
        this.compraRepositorio = compraRepositorio;
        this.feedbackRepositorio = feedbackRepositorio;
        this.ticketDiarioRepositorio = ticketDiarioRepositorio;
        this.novoClienteRepositorio = novoClienteRepositorio;
        this.cartaoConcluidoRepositorio = cartaoConcluidoRepositorio;
        this.frequenciaClienteRepositorio = frequenciaClienteRepositorio;
        this.origemClienteRepositorio = origemClienteRepositorio;
        this.horarioVisitaRepositorio = horarioVisitaRepositorio;
        this.perfilClienteRepositorio = perfilClienteRepositorio;
        this.dashboardMapper = dashboardMapper;
    }

    public List<CompraDashboardRespostaDTO> listarCompra(CompraDashboard filtro) {
        return dashboardMapper.paraCompraLista(compraRepositorio.findAll(
                Example.of(filtro, FILTRO), Sort.by(Sort.Direction.DESC, "dataHora")
        ));
    }

    public List<FeedbackDashboardRespostaDTO> listarFeedback(FeedbackDashboard filtro) {
        return dashboardMapper.paraFeedbackLista(feedbackRepositorio.findAll(
                Example.of(filtro, FILTRO), Sort.by(Sort.Direction.DESC, "dataHora")
        ));
    }

    public List<TicketDiarioDashboardRespostaDTO> listarTicketDiario(TicketDiarioDashboard filtro) {
        return dashboardMapper.paraTicketDiarioLista(ticketDiarioRepositorio.findAll(
                Example.of(filtro, FILTRO), Sort.by(Sort.Direction.ASC, "dataCompra")
        ));
    }

    public List<NovoClienteDashboardRespostaDTO> listarNovoCliente(NovoClienteDashboard filtro) {
        return dashboardMapper.paraNovoClienteLista(novoClienteRepositorio.findAll(
                Example.of(filtro, FILTRO), Sort.by(Sort.Direction.DESC, "criadoEm")
        ));
    }

    public List<CartaoConcluidoDashboardRespostaDTO> listarCartaoConcluido(CartaoConcluidoDashboard filtro) {
        return dashboardMapper.paraCartaoConcluidoLista(cartaoConcluidoRepositorio.findAll(
                Example.of(filtro, FILTRO), Sort.by(Sort.Direction.DESC, "dataConclusao")
        ));
    }

    public List<FrequenciaClienteDashboardRespostaDTO> listarFrequenciaCliente(FrequenciaClienteDashboard filtro) {
        return dashboardMapper.paraFrequenciaClienteLista(frequenciaClienteRepositorio.findAll(
                Example.of(filtro, FILTRO), Sort.by(Sort.Direction.DESC, "quantidadeVisitas")
        ));
    }

    public List<OrigemClienteDashboardRespostaDTO> listarOrigemCliente(OrigemClienteDashboard filtro) {
        return dashboardMapper.paraOrigemClienteLista(origemClienteRepositorio.findAll(
                Example.of(filtro, FILTRO), Sort.by(Sort.Direction.DESC, "quantidadeClientes")
        ));
    }

    public List<HorarioVisitaDashboardRespostaDTO> listarHorarioVisita(HorarioVisitaDashboard filtro) {
        return dashboardMapper.paraHorarioVisitaLista(horarioVisitaRepositorio.findAll(
                Example.of(filtro, FILTRO), Sort.by(Sort.Direction.ASC, "diaSemana").and(Sort.by(Sort.Direction.ASC, "hora"))
        ));
    }

    public List<PerfilClienteDashboardRespostaDTO> listarPerfilCliente(PerfilClienteDashboard filtro) {
        return dashboardMapper.paraPerfilClienteLista(perfilClienteRepositorio.findAll(
                Example.of(filtro, FILTRO), Sort.by(Sort.Direction.ASC, "nome")
        ));
    }
}
