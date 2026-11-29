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
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDate;

@Service
@Transactional(readOnly = true)
public class DashboardService {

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

    private String normalizarFiltro(String valor) {
        if (valor == null || valor.isBlank()) {
            return null;
        }
        return valor.trim();
    }

    public List<CompraDashboardRespostaDTO> listarCompra(
            Integer idResgate,
            Integer idUsuario,
            String nomeCliente,
            Integer idCodigo,
            BigDecimal valor,
            LocalDateTime dataHora,
            LocalDate dataCompra,
            Integer diaSemana,
            Integer hora
    ) {
        return dashboardMapper.paraCompraLista(
                compraRepositorio.buscarComFiltros(
                        idResgate,
                        idUsuario,
                        normalizarFiltro(nomeCliente),
                        idCodigo,
                        valor,
                        dataHora,
                        dataCompra,
                        diaSemana,
                        hora
                )
        );
    }

    public List<FeedbackDashboardRespostaDTO> listarFeedback(
            Integer idFeedback,
            Integer nota,
            String comentario,
            LocalDateTime dataHora,
            Integer idUsuario,
            String nomeCliente
    ) {
        return dashboardMapper.paraFeedbackLista(
                feedbackRepositorio.buscarComFiltros(
                        idFeedback,
                        nota,
                        normalizarFiltro(comentario),
                        dataHora,
                        idUsuario,
                        normalizarFiltro(nomeCliente)
                )
        );
    }

    public List<TicketDiarioDashboardRespostaDTO> listarTicketDiario(
            LocalDate dataCompra,
            Long quantidadeCompras,
            BigDecimal ticketMedio,
            BigDecimal valorTotal
    ) {
        return dashboardMapper.paraTicketDiarioLista(
                ticketDiarioRepositorio.buscarComFiltros(
                        dataCompra,
                        quantidadeCompras,
                        ticketMedio,
                        valorTotal
                )
        );
    }

    public List<NovoClienteDashboardRespostaDTO> listarNovoCliente(
            Integer idUsuario,
            String nome,
            LocalDateTime criadoEm,
            LocalDate dtNasc,
            String cidade,
            String regiao
    ) {
        return dashboardMapper.paraNovoClienteLista(
                novoClienteRepositorio.buscarComFiltros(
                        idUsuario,
                        normalizarFiltro(nome),
                        criadoEm,
                        dtNasc,
                        normalizarFiltro(cidade),
                        normalizarFiltro(regiao)
                )
        );
    }

    public List<CartaoConcluidoDashboardRespostaDTO> listarCartaoConcluido(
            Integer idConclusao,
            Integer idUsuario,
            String nomeCliente,
            LocalDateTime dataConclusao
    ) {
        return dashboardMapper.paraCartaoConcluidoLista(
                cartaoConcluidoRepositorio.buscarComFiltros(
                        idConclusao,
                        idUsuario,
                        normalizarFiltro(nomeCliente),
                        dataConclusao
                )
        );
    }

    public List<FrequenciaClienteDashboardRespostaDTO> listarFrequenciaCliente(
            Integer idUsuario,
            String nomeCliente,
            Long quantidadeVisitas,
            LocalDateTime primeiraVisita,
            LocalDateTime ultimaVisita
    ) {
        return dashboardMapper.paraFrequenciaClienteLista(
                frequenciaClienteRepositorio.buscarComFiltros(
                        idUsuario,
                        normalizarFiltro(nomeCliente),
                        quantidadeVisitas,
                        primeiraVisita,
                        ultimaVisita
                )
        );
    }

    public List<OrigemClienteDashboardRespostaDTO> listarOrigemCliente(
            String localidade,
            Long quantidadeClientes
    ) {
        return dashboardMapper.paraOrigemClienteLista(
                origemClienteRepositorio.buscarComFiltros(
                        normalizarFiltro(localidade),
                        quantidadeClientes
                )
        );
    }

    public List<HorarioVisitaDashboardRespostaDTO> listarHorarioVisita(
            Integer diaSemana,
            String nomeDia,
            Integer hora,
            Long quantidadeVisitas
    ) {
        return dashboardMapper.paraHorarioVisitaLista(
                horarioVisitaRepositorio.buscarComFiltros(
                        diaSemana,
                        normalizarFiltro(nomeDia),
                        hora,
                        quantidadeVisitas
                )
        );
    }

    public List<PerfilClienteDashboardRespostaDTO> listarPerfilCliente(
            Integer idUsuario,
            String nome,
            String telefone,
            Integer idade,
            String cidade,
            String regiao,
            Long quantidadeVisitas,
            BigDecimal valorTotalGasto,
            BigDecimal ticketMedio,
            LocalDateTime ultimaCompra
    ) {
        return dashboardMapper.paraPerfilClienteLista(
                perfilClienteRepositorio.buscarComFiltros(
                        idUsuario,
                        normalizarFiltro(nome),
                        normalizarFiltro(telefone),
                        idade,
                        normalizarFiltro(cidade),
                        normalizarFiltro(regiao),
                        quantidadeVisitas,
                        valorTotalGasto,
                        ticketMedio,
                        ultimaCompra
                )
        );
    }
}
