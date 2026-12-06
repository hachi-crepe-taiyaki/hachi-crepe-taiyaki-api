package com.hachi.api.service;

import com.hachi.api.DTO.CartaoConcluidoDashboardRespostaDTO;
import com.hachi.api.DTO.CompraDashboardRespostaDTO;
import com.hachi.api.DTO.FeedbackDashboardRespostaDTO;
import com.hachi.api.DTO.FrequenciaClienteDashboardRespostaDTO;
import com.hachi.api.DTO.HorarioVisitaDashboardRespostaDTO;
import com.hachi.api.DTO.NovoClienteDashboardRespostaDTO;
import com.hachi.api.DTO.OrigemClienteDashboardRespostaDTO;
import com.hachi.api.DTO.PerfilClienteDashboardRespostaDTO;
import com.hachi.api.DTO.TicketDiarioDashboardRespostaDTO;
import com.hachi.api.Entity.CartaoConcluidoDashboard;
import com.hachi.api.Entity.CompraDashboard;
import com.hachi.api.Entity.FeedbackDashboard;
import com.hachi.api.Entity.FrequenciaClienteDashboard;
import com.hachi.api.Entity.HorarioVisitaDashboard;
import com.hachi.api.Entity.NovoClienteDashboard;
import com.hachi.api.Entity.OrigemClienteDashboard;
import com.hachi.api.Entity.PerfilClienteDashboard;
import com.hachi.api.Entity.TicketDiarioDashboard;
import com.hachi.api.Mapper.DashboardMapper;
import com.hachi.api.Repository.CartaoConcluidoDashboardRepository;
import com.hachi.api.Repository.CompraDashboardRepository;
import com.hachi.api.Repository.FeedbackDashboardRepository;
import com.hachi.api.Repository.FrequenciaClienteDashboardRepository;
import com.hachi.api.Repository.HorarioVisitaDashboardRepository;
import com.hachi.api.Repository.NovoClienteDashboardRepository;
import com.hachi.api.Repository.OrigemClienteDashboardRepository;
import com.hachi.api.Repository.PerfilClienteDashboardRepository;
import com.hachi.api.Repository.TicketDiarioDashboardRepository;
import com.hachi.api.Service.DashboardService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@ExtendWith(MockitoExtension.class)
@DisplayName("9. Dashboard Service Testes")
class DashboardServiceTest {

    @Mock
    private CompraDashboardRepository compraRepositorio;
    @Mock
    private FeedbackDashboardRepository feedbackRepositorio;
    @Mock
    private TicketDiarioDashboardRepository ticketDiarioRepositorio;
    @Mock
    private NovoClienteDashboardRepository novoClienteRepositorio;
    @Mock
    private CartaoConcluidoDashboardRepository cartaoConcluidoRepositorio;
    @Mock
    private FrequenciaClienteDashboardRepository frequenciaClienteRepositorio;
    @Mock
    private OrigemClienteDashboardRepository origemClienteRepositorio;
    @Mock
    private HorarioVisitaDashboardRepository horarioVisitaRepositorio;
    @Mock
    private PerfilClienteDashboardRepository perfilClienteRepositorio;
    @Mock
    private DashboardMapper dashboardMapper;

    @InjectMocks
    private DashboardService dashboardService;

    @Nested
    @DisplayName("9.1 Cenários método listarCompra")
    class ListarCompraTest {

        @Test
        @DisplayName("9.1.1 Deve listar compras com os filtros informados")
        void deveListarCompraComSucesso() {
            // Given
            Integer idResgate = 1;
            Integer idUsuario = 2;
            Integer idCodigo = 3;
            BigDecimal valor = new BigDecimal("45.00");
            LocalDateTime dataHora = LocalDateTime.of(2026, 12, 1, 14, 30);
            LocalDate dataCompra = LocalDate.of(2026, 12, 1);
            Integer diaSemana = 2;
            Integer hora = 14;
            List<CompraDashboard> compras = List.of(new CompraDashboard());
            List<CompraDashboardRespostaDTO> respostas = List.of(new CompraDashboardRespostaDTO());

            // When
            Mockito.when(compraRepositorio.buscarComFiltros(idResgate, idUsuario, "Marley", idCodigo, valor,
                    dataHora, dataCompra, diaSemana, hora)).thenReturn(compras);
            Mockito.when(dashboardMapper.paraCompraLista(compras)).thenReturn(respostas);

            List<CompraDashboardRespostaDTO> resultado = dashboardService.listarCompra(idResgate, idUsuario,
                    "  Marley  ", idCodigo, valor, dataHora, dataCompra, diaSemana, hora);

            // Then
            Assertions.assertEquals(respostas, resultado);
            Mockito.verify(compraRepositorio, Mockito.times(1)).buscarComFiltros(idResgate, idUsuario, "Marley",
                    idCodigo, valor, dataHora, dataCompra, diaSemana, hora);
            Mockito.verify(dashboardMapper, Mockito.times(1)).paraCompraLista(compras);
        }
    }

    @Nested
    @DisplayName("9.2 Cenários método listarFeedback")
    class ListarFeedbackTest {

        @Test
        @DisplayName("9.2.1 Deve listar feedbacks com os filtros informados")
        void deveListarFeedbackComSucesso() {
            // Given
            Integer idFeedback = 1;
            Integer nota = 5;
            LocalDateTime dataHora = LocalDateTime.of(2026, 12, 1, 15, 0);
            Integer idUsuario = 2;
            List<FeedbackDashboard> feedbacks = List.of(new FeedbackDashboard());
            List<FeedbackDashboardRespostaDTO> respostas = List.of(new FeedbackDashboardRespostaDTO());

            // When
            Mockito.when(feedbackRepositorio.buscarComFiltros(idFeedback, nota, "Excelente atendimento",
                    dataHora, idUsuario, "Julia")).thenReturn(feedbacks);
            Mockito.when(dashboardMapper.paraFeedbackLista(feedbacks)).thenReturn(respostas);

            List<FeedbackDashboardRespostaDTO> resultado = dashboardService.listarFeedback(idFeedback, nota,
                    "  Excelente atendimento  ", dataHora, idUsuario, "  Julia  ");

            // Then
            Assertions.assertEquals(respostas, resultado);
            Mockito.verify(feedbackRepositorio, Mockito.times(1)).buscarComFiltros(idFeedback, nota,
                    "Excelente atendimento", dataHora, idUsuario, "Julia");
            Mockito.verify(dashboardMapper, Mockito.times(1)).paraFeedbackLista(feedbacks);
        }
    }

    @Nested
    @DisplayName("9.3 Cenários método listarTicketDiario")
    class ListarTicketDiarioTest {

        @Test
        @DisplayName("9.3.1 Deve listar tickets diários com os filtros informados")
        void deveListarTicketDiarioComSucesso() {
            // Given
            LocalDate dataCompra = LocalDate.of(2026, 12, 1);
            Long quantidadeCompras = 10L;
            BigDecimal ticketMedio = new BigDecimal("32.50");
            BigDecimal valorTotal = new BigDecimal("325.00");
            List<TicketDiarioDashboard> tickets = List.of(new TicketDiarioDashboard());
            List<TicketDiarioDashboardRespostaDTO> respostas =
                    List.of(new TicketDiarioDashboardRespostaDTO());

            // When
            Mockito.when(ticketDiarioRepositorio.buscarComFiltros(dataCompra, quantidadeCompras,
                    ticketMedio, valorTotal)).thenReturn(tickets);
            Mockito.when(dashboardMapper.paraTicketDiarioLista(tickets)).thenReturn(respostas);

            List<TicketDiarioDashboardRespostaDTO> resultado = dashboardService.listarTicketDiario(
                    dataCompra, quantidadeCompras, ticketMedio, valorTotal);

            // Then
            Assertions.assertEquals(respostas, resultado);
            Mockito.verify(ticketDiarioRepositorio, Mockito.times(1)).buscarComFiltros(dataCompra,
                    quantidadeCompras, ticketMedio, valorTotal);
            Mockito.verify(dashboardMapper, Mockito.times(1)).paraTicketDiarioLista(tickets);
        }
    }

    @Nested
    @DisplayName("9.4 Cenários método listarNovoCliente")
    class ListarNovoClienteTest {

        @Test
        @DisplayName("9.4.1 Deve listar novos clientes com os filtros informados")
        void deveListarNovoClienteComSucesso() {
            // Given
            Integer idUsuario = 1;
            LocalDateTime criadoEm = LocalDateTime.of(2026, 12, 1, 10, 0);
            LocalDate dtNasc = LocalDate.of(2000, 5, 10);
            List<NovoClienteDashboard> clientes = List.of(new NovoClienteDashboard());
            List<NovoClienteDashboardRespostaDTO> respostas =
                    List.of(new NovoClienteDashboardRespostaDTO());

            // When
            Mockito.when(novoClienteRepositorio.buscarComFiltros(idUsuario, "Leonardo", criadoEm,
                    dtNasc, "Sao Paulo", "Centro")).thenReturn(clientes);
            Mockito.when(dashboardMapper.paraNovoClienteLista(clientes)).thenReturn(respostas);

            List<NovoClienteDashboardRespostaDTO> resultado = dashboardService.listarNovoCliente(idUsuario,
                    "  Leonardo  ", criadoEm, dtNasc, "  Sao Paulo  ", "  Centro  ");

            // Then
            Assertions.assertEquals(respostas, resultado);
            Mockito.verify(novoClienteRepositorio, Mockito.times(1)).buscarComFiltros(idUsuario,
                    "Leonardo", criadoEm, dtNasc, "Sao Paulo", "Centro");
            Mockito.verify(dashboardMapper, Mockito.times(1)).paraNovoClienteLista(clientes);
        }
    }

    @Nested
    @DisplayName("9.5 Cenários método listarCartaoConcluido")
    class ListarCartaoConcluidoTest {

        @Test
        @DisplayName("9.5.1 Deve listar cartões concluídos com os filtros informados")
        void deveListarCartaoConcluidoComSucesso() {
            // Given
            Integer idConclusao = 1;
            Integer idUsuario = 2;
            LocalDateTime dataConclusao = LocalDateTime.of(2026, 12, 1, 16, 0);
            List<CartaoConcluidoDashboard> cartoes =
                    List.of(new CartaoConcluidoDashboard());
            List<CartaoConcluidoDashboardRespostaDTO> respostas =
                    List.of(new CartaoConcluidoDashboardRespostaDTO());

            // When
            Mockito.when(cartaoConcluidoRepositorio.buscarComFiltros(idConclusao, idUsuario,
                    "Marley", dataConclusao)).thenReturn(cartoes);
            Mockito.when(dashboardMapper.paraCartaoConcluidoLista(cartoes)).thenReturn(respostas);

            List<CartaoConcluidoDashboardRespostaDTO> resultado = dashboardService.listarCartaoConcluido(
                    idConclusao, idUsuario, "  Marley  ", dataConclusao);

            // Then
            Assertions.assertEquals(respostas, resultado);
            Mockito.verify(cartaoConcluidoRepositorio, Mockito.times(1)).buscarComFiltros(idConclusao,
                    idUsuario, "Marley", dataConclusao);
            Mockito.verify(dashboardMapper, Mockito.times(1)).paraCartaoConcluidoLista(cartoes);
        }
    }

    @Nested
    @DisplayName("9.6 Cenários método listarFrequenciaCliente")
    class ListarFrequenciaClienteTest {

        @Test
        @DisplayName("9.6.1 Deve listar frequência de clientes com os filtros informados")
        void deveListarFrequenciaClienteComSucesso() {
            // Given
            Integer idUsuario = 1;
            Long quantidadeVisitas = 12L;
            LocalDateTime primeiraVisita = LocalDateTime.of(2026, 1, 1, 10, 0);
            LocalDateTime ultimaVisita = LocalDateTime.of(2026, 12, 1, 10, 0);
            List<FrequenciaClienteDashboard> frequencias =
                    List.of(new FrequenciaClienteDashboard());
            List<FrequenciaClienteDashboardRespostaDTO> respostas =
                    List.of(new FrequenciaClienteDashboardRespostaDTO());

            // When
            Mockito.when(frequenciaClienteRepositorio.buscarComFiltros(idUsuario, "Julia",
                    quantidadeVisitas, primeiraVisita, ultimaVisita)).thenReturn(frequencias);
            Mockito.when(dashboardMapper.paraFrequenciaClienteLista(frequencias)).thenReturn(respostas);

            List<FrequenciaClienteDashboardRespostaDTO> resultado = dashboardService.listarFrequenciaCliente(
                    idUsuario, "  Julia  ", quantidadeVisitas, primeiraVisita, ultimaVisita);

            // Then
            Assertions.assertEquals(respostas, resultado);
            Mockito.verify(frequenciaClienteRepositorio, Mockito.times(1)).buscarComFiltros(idUsuario,
                    "Julia", quantidadeVisitas, primeiraVisita, ultimaVisita);
            Mockito.verify(dashboardMapper, Mockito.times(1)).paraFrequenciaClienteLista(frequencias);
        }
    }

    @Nested
    @DisplayName("9.7 Cenários método listarOrigemCliente")
    class ListarOrigemClienteTest {

        @Test
        @DisplayName("9.7.1 Deve listar origem de clientes com os filtros informados")
        void deveListarOrigemClienteComSucesso() {
            // Given
            Long quantidadeClientes = 20L;
            List<OrigemClienteDashboard> origens = List.of(new OrigemClienteDashboard());
            List<OrigemClienteDashboardRespostaDTO> respostas =
                    List.of(new OrigemClienteDashboardRespostaDTO());

            // When
            Mockito.when(origemClienteRepositorio.buscarComFiltros("Centro", quantidadeClientes))
                    .thenReturn(origens);
            Mockito.when(dashboardMapper.paraOrigemClienteLista(origens)).thenReturn(respostas);

            List<OrigemClienteDashboardRespostaDTO> resultado =
                    dashboardService.listarOrigemCliente("  Centro  ", quantidadeClientes);

            // Then
            Assertions.assertEquals(respostas, resultado);
            Mockito.verify(origemClienteRepositorio, Mockito.times(1))
                    .buscarComFiltros("Centro", quantidadeClientes);
            Mockito.verify(dashboardMapper, Mockito.times(1)).paraOrigemClienteLista(origens);
        }
    }

    @Nested
    @DisplayName("9.8 Cenários método listarHorarioVisita")
    class ListarHorarioVisitaTest {

        @Test
        @DisplayName("9.8.1 Deve listar horários de visita com os filtros informados")
        void deveListarHorarioVisitaComSucesso() {
            // Given
            Integer diaSemana = 2;
            Integer hora = 14;
            Long quantidadeVisitas = 8L;
            List<HorarioVisitaDashboard> horarios =
                    List.of(new HorarioVisitaDashboard());
            List<HorarioVisitaDashboardRespostaDTO> respostas =
                    List.of(new HorarioVisitaDashboardRespostaDTO());

            // When
            Mockito.when(horarioVisitaRepositorio.buscarComFiltros(diaSemana, "Terca-feira",
                    hora, quantidadeVisitas)).thenReturn(horarios);
            Mockito.when(dashboardMapper.paraHorarioVisitaLista(horarios)).thenReturn(respostas);

            List<HorarioVisitaDashboardRespostaDTO> resultado = dashboardService.listarHorarioVisita(
                    diaSemana, "  Terca-feira  ", hora, quantidadeVisitas);

            // Then
            Assertions.assertEquals(respostas, resultado);
            Mockito.verify(horarioVisitaRepositorio, Mockito.times(1)).buscarComFiltros(diaSemana,
                    "Terca-feira", hora, quantidadeVisitas);
            Mockito.verify(dashboardMapper, Mockito.times(1)).paraHorarioVisitaLista(horarios);
        }
    }

    @Nested
    @DisplayName("9.9 Cenários método listarPerfilCliente")
    class ListarPerfilClienteTest {

        @Test
        @DisplayName("9.9.1 Deve listar perfis de clientes com os filtros informados")
        void deveListarPerfilClienteComSucesso() {
            // Given
            Integer idUsuario = 1;
            Integer idade = 26;
            Long quantidadeVisitas = 15L;
            BigDecimal valorTotalGasto = new BigDecimal("750.00");
            BigDecimal ticketMedio = new BigDecimal("50.00");
            LocalDateTime ultimaCompra = LocalDateTime.of(2026, 12, 1, 18, 0);
            List<PerfilClienteDashboard> perfis =
                    List.of(new PerfilClienteDashboard());
            List<PerfilClienteDashboardRespostaDTO> respostas =
                    List.of(new PerfilClienteDashboardRespostaDTO());

            // When
            Mockito.when(perfilClienteRepositorio.buscarComFiltros(idUsuario, "Marley", "11999999999",
                    idade, "Sao Paulo", "Centro", quantidadeVisitas, valorTotalGasto,
                    ticketMedio, ultimaCompra)).thenReturn(perfis);
            Mockito.when(dashboardMapper.paraPerfilClienteLista(perfis)).thenReturn(respostas);

            List<PerfilClienteDashboardRespostaDTO> resultado = dashboardService.listarPerfilCliente(
                    idUsuario, "  Marley  ", "  11999999999  ", idade, "  Sao Paulo  ", "  Centro  ",
                    quantidadeVisitas, valorTotalGasto, ticketMedio, ultimaCompra);

            // Then
            Assertions.assertEquals(respostas, resultado);
            Mockito.verify(perfilClienteRepositorio, Mockito.times(1)).buscarComFiltros(idUsuario,
                    "Marley", "11999999999", idade, "Sao Paulo", "Centro", quantidadeVisitas,
                    valorTotalGasto, ticketMedio, ultimaCompra);
            Mockito.verify(dashboardMapper, Mockito.times(1)).paraPerfilClienteLista(perfis);
        }
    }

    @Nested
    @DisplayName("9.10 Cenários normalização dos filtros")
    class NormalizarFiltrosTest {

        @Test
        @DisplayName("9.10.1 Deve transformar filtros em branco em nulo")
        void deveTransformarFiltrosEmBrancoEmNulo() {
            // When
            dashboardService.listarCompra(null, null, "   ", null, null, null, null, null, null);
            dashboardService.listarFeedback(null, null, "   ", null, null, "   ");
            dashboardService.listarNovoCliente(null, "   ", null, null, "   ", "   ");
            dashboardService.listarCartaoConcluido(null, null, "   ", null);
            dashboardService.listarFrequenciaCliente(null, "   ", null, null, null);
            dashboardService.listarOrigemCliente("   ", null);
            dashboardService.listarHorarioVisita(null, "   ", null, null);
            dashboardService.listarPerfilCliente(null, "   ", "   ", null, "   ", "   ",
                    null, null, null, null);

            // Then
            Mockito.verify(compraRepositorio).buscarComFiltros(null, null, null, null, null,
                    null, null, null, null);
            Mockito.verify(feedbackRepositorio).buscarComFiltros(null, null, null, null, null, null);
            Mockito.verify(novoClienteRepositorio).buscarComFiltros(null, null, null, null, null, null);
            Mockito.verify(cartaoConcluidoRepositorio).buscarComFiltros(null, null, null, null);
            Mockito.verify(frequenciaClienteRepositorio).buscarComFiltros(null, null, null, null, null);
            Mockito.verify(origemClienteRepositorio).buscarComFiltros(null, null);
            Mockito.verify(horarioVisitaRepositorio).buscarComFiltros(null, null, null, null);
            Mockito.verify(perfilClienteRepositorio).buscarComFiltros(null, null, null, null, null,
                    null, null, null, null, null);
        }
    }

    @Nested
    @DisplayName("9.11 Cenários de erro")
    class FalhasTest {

        @Test
        @DisplayName("9.11.1 Deve propagar erro ao buscar compras")
        void devePropagarErroAoBuscarCompras() {
            // Given
            Mockito.when(compraRepositorio.buscarComFiltros(null, null, null, null, null,
                    null, null, null, null)).thenThrow(new IllegalStateException("Erro no repositório"));

            // When / Then
            Assertions.assertThrows(IllegalStateException.class,
                    () -> dashboardService.listarCompra(null, null, null, null, null,
                            null, null, null, null));
            Mockito.verifyNoInteractions(dashboardMapper);
        }

        @Test
        @DisplayName("9.11.2 Deve propagar erro ao buscar feedbacks")
        void devePropagarErroAoBuscarFeedbacks() {
            // Given
            Mockito.when(feedbackRepositorio.buscarComFiltros(null, null, null, null, null, null))
                    .thenThrow(new IllegalStateException("Erro no repositório"));

            // When / Then
            Assertions.assertThrows(IllegalStateException.class,
                    () -> dashboardService.listarFeedback(null, null, null, null, null, null));
            Mockito.verifyNoInteractions(dashboardMapper);
        }

        @Test
        @DisplayName("9.11.3 Deve propagar erro ao buscar tickets diários")
        void devePropagarErroAoBuscarTicketsDiarios() {
            // Given
            Mockito.when(ticketDiarioRepositorio.buscarComFiltros(null, null, null, null))
                    .thenThrow(new IllegalStateException("Erro no repositório"));

            // When / Then
            Assertions.assertThrows(IllegalStateException.class,
                    () -> dashboardService.listarTicketDiario(null, null, null, null));
            Mockito.verifyNoInteractions(dashboardMapper);
        }

        @Test
        @DisplayName("9.11.4 Deve propagar erro ao buscar novos clientes")
        void devePropagarErroAoBuscarNovosClientes() {
            // Given
            Mockito.when(novoClienteRepositorio.buscarComFiltros(null, null, null, null, null, null))
                    .thenThrow(new IllegalStateException("Erro no repositório"));

            // When / Then
            Assertions.assertThrows(IllegalStateException.class,
                    () -> dashboardService.listarNovoCliente(null, null, null, null, null, null));
            Mockito.verifyNoInteractions(dashboardMapper);
        }

        @Test
        @DisplayName("9.11.5 Deve propagar erro ao buscar cartões concluídos")
        void devePropagarErroAoBuscarCartoesConcluidos() {
            // Given
            Mockito.when(cartaoConcluidoRepositorio.buscarComFiltros(null, null, null, null))
                    .thenThrow(new IllegalStateException("Erro no repositório"));

            // When / Then
            Assertions.assertThrows(IllegalStateException.class,
                    () -> dashboardService.listarCartaoConcluido(null, null, null, null));
            Mockito.verifyNoInteractions(dashboardMapper);
        }

        @Test
        @DisplayName("9.11.6 Deve propagar erro ao buscar frequência de clientes")
        void devePropagarErroAoBuscarFrequenciaDeClientes() {
            // Given
            Mockito.when(frequenciaClienteRepositorio.buscarComFiltros(null, null, null, null, null))
                    .thenThrow(new IllegalStateException("Erro no repositório"));

            // When / Then
            Assertions.assertThrows(IllegalStateException.class,
                    () -> dashboardService.listarFrequenciaCliente(null, null, null, null, null));
            Mockito.verifyNoInteractions(dashboardMapper);
        }

        @Test
        @DisplayName("9.11.7 Deve propagar erro ao buscar origem de clientes")
        void devePropagarErroAoBuscarOrigemDeClientes() {
            // Given
            Mockito.when(origemClienteRepositorio.buscarComFiltros(null, null))
                    .thenThrow(new IllegalStateException("Erro no repositório"));

            // When / Then
            Assertions.assertThrows(IllegalStateException.class,
                    () -> dashboardService.listarOrigemCliente(null, null));
            Mockito.verifyNoInteractions(dashboardMapper);
        }

        @Test
        @DisplayName("9.11.8 Deve propagar erro ao buscar horários de visita")
        void devePropagarErroAoBuscarHorariosDeVisita() {
            // Given
            Mockito.when(horarioVisitaRepositorio.buscarComFiltros(null, null, null, null))
                    .thenThrow(new IllegalStateException("Erro no repositório"));

            // When / Then
            Assertions.assertThrows(IllegalStateException.class,
                    () -> dashboardService.listarHorarioVisita(null, null, null, null));
            Mockito.verifyNoInteractions(dashboardMapper);
        }

        @Test
        @DisplayName("9.11.9 Deve propagar erro ao buscar perfis de clientes")
        void devePropagarErroAoBuscarPerfisDeClientes() {
            // Given
            Mockito.when(perfilClienteRepositorio.buscarComFiltros(null, null, null, null, null,
                    null, null, null, null, null)).thenThrow(new IllegalStateException("Erro no repositório"));

            // When / Then
            Assertions.assertThrows(IllegalStateException.class,
                    () -> dashboardService.listarPerfilCliente(null, null, null, null, null,
                            null, null, null, null, null));
            Mockito.verifyNoInteractions(dashboardMapper);
        }

        @Test
        @DisplayName("9.11.10 Deve propagar erro ao converter resultados para DTO")
        void devePropagarErroAoConverterResultados() {
            // Given
            List<CompraDashboard> compras = List.of(new CompraDashboard());
            Mockito.when(compraRepositorio.buscarComFiltros(null, null, null, null, null,
                    null, null, null, null)).thenReturn(compras);
            Mockito.when(dashboardMapper.paraCompraLista(compras))
                    .thenThrow(new IllegalStateException("Erro no mapper"));

            // When / Then
            Assertions.assertThrows(IllegalStateException.class,
                    () -> dashboardService.listarCompra(null, null, null, null, null,
                            null, null, null, null));
            Mockito.verify(compraRepositorio, Mockito.times(1)).buscarComFiltros(null, null, null,
                    null, null, null, null, null, null);
        }
    }
}
