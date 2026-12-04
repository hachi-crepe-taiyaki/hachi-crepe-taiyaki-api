package com.hachi.api.service;

import com.hachi.api.DTO.FeedbackCadastroDTO;
import com.hachi.api.DTO.FeedbackRespostaDTO;
import com.hachi.api.Entity.Feedback;
import com.hachi.api.Entity.Usuario;
import com.hachi.api.Mapper.FeedbackMapper;
import com.hachi.api.Repository.FeedbackRepository;
import com.hachi.api.Repository.UsuarioRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@ExtendWith(MockitoExtension.class)
@DisplayName("5. Feedback Service Testes")
class FeedbackServiceTest {

    @Mock
    private UsuarioRepository usuarioRepositorio;
    @Mock
    private FeedbackRepository feedbackRepositorio;
    @Mock
    private FeedbackMapper feedbackMapeador;

    @InjectMocks
    private com.hachi.api.Service.FeedbackService feedbackService;

    private Usuario criarUsuario(Integer id, Integer status) {
        Usuario usuario = new Usuario();
        usuario.setIdUsuario(id);
        usuario.setStatusUsuario(status);
        return usuario;
    }

    @Nested
    @DisplayName("5.1 Cenários método cadastrarFeedback")
    class CadastrarFeedbackTest {

        @Test
        @DisplayName("5.1.1 Deve cadastrar feedback com sucesso")
        void deveCadastrarFeedbackComSucesso() {
            // Given
            Integer idUsuario = 1;
            Usuario usuario = criarUsuario(idUsuario, 1);

            FeedbackCadastroDTO dto = new FeedbackCadastroDTO();
            dto.setNota(5);
            dto.setComentario("  Atendimento ótimo!  ");

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(usuario);

            // Then
            Assertions.assertDoesNotThrow(() -> feedbackService.cadastrarFeedback(idUsuario, dto));
            Mockito.verify(feedbackRepositorio, Mockito.times(1)).save(Mockito.any(Feedback.class));
        }

        @Test
        @DisplayName("5.1.2 Deve lançar 401 quando id do usuário autenticado for nulo")
        void deveLancarUnauthorizedQuandoIdNulo() {
            // Given
            Integer idUsuario = null;

            FeedbackCadastroDTO dto = new FeedbackCadastroDTO();
            dto.setNota(5);
            dto.setComentario("Muito bom");

            // When
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> feedbackService.cadastrarFeedback(idUsuario, dto));

            // Then
            Assertions.assertEquals(HttpStatus.UNAUTHORIZED, exception.getStatusCode());
            Assertions.assertEquals("É necessário estar autenticado para enviar um feedback.", exception.getReason());
            Mockito.verifyNoInteractions(usuarioRepositorio);
            Mockito.verifyNoInteractions(feedbackRepositorio);
        }

        @Test
        @DisplayName("5.1.3 Deve lançar 404 quando usuário não for encontrado")
        void deveLancarNotFoundQuandoUsuarioNaoEncontrado() {
            // Given
            Integer idUsuario = 99;

            FeedbackCadastroDTO dto = new FeedbackCadastroDTO();
            dto.setNota(4);
            dto.setComentario("Muito bom");

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(null);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> feedbackService.cadastrarFeedback(idUsuario, dto));

            Assertions.assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
            Assertions.assertEquals("Usuário não encontrado ou inativo.", exception.getReason());
            Mockito.verifyNoInteractions(feedbackRepositorio);
        }

        @Test
        @DisplayName("5.1.4 Deve lançar 404 quando usuário estiver inativo")
        void deveLancarNotFoundQuandoUsuarioInativo() {
            // Given
            Integer idUsuario = 1;
            Usuario usuarioInativo = criarUsuario(idUsuario, 0);

            FeedbackCadastroDTO dto = new FeedbackCadastroDTO();
            dto.setNota(4);
            dto.setComentario("Muito bom");

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(usuarioInativo);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> feedbackService.cadastrarFeedback(idUsuario, dto));

            Assertions.assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
            Assertions.assertEquals("Usuário não encontrado ou inativo.", exception.getReason());
            Mockito.verifyNoInteractions(feedbackRepositorio);
        }
    }

    // A data final é inclusiva por dia: 10/01 vira "antes de 11/01 às 00:00"
    @Nested
    @DisplayName("5.2 Cenários método listarFeedbacks")
    class ListarFeedbacksTest {

        private final LocalDate dataInicio = LocalDate.of(2026, 1, 1);
        private final LocalDate dataFim = LocalDate.of(2026, 1, 10);
        private final LocalDateTime inicio = LocalDateTime.of(2026, 1, 1, 0, 0);
        private final LocalDateTime fimExclusivo = LocalDateTime.of(2026, 1, 11, 0, 0);

        @Test
        @DisplayName("5.2.1 Deve listar por usuário, data inicial e data final")
        void deveListarPorUsuarioEPeriodo() {
            // Given
            Integer idUsuario = 1;
            List<Feedback> feedbacks = List.of(new Feedback());
            List<FeedbackRespostaDTO> respostas = List.of(new FeedbackRespostaDTO());

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(criarUsuario(idUsuario, 1));
            Mockito.when(feedbackRepositorio
                            .findByUsuario_IdUsuarioAndDataHoraGreaterThanEqualAndDataHoraLessThanOrderByDataHoraDesc(
                                    idUsuario, inicio, fimExclusivo))
                    .thenReturn(feedbacks);
            Mockito.when(feedbackMapeador.paraRespostas(feedbacks)).thenReturn(respostas);

            List<FeedbackRespostaDTO> resultado = feedbackService.listarFeedbacks(idUsuario, dataInicio, dataFim);

            // Then
            Assertions.assertEquals(respostas, resultado);
        }

        @Test
        @DisplayName("5.2.2 Deve listar por usuário e data inicial")
        void deveListarPorUsuarioEDataInicial() {
            // Given
            Integer idUsuario = 1;
            List<Feedback> feedbacks = List.of(new Feedback());
            List<FeedbackRespostaDTO> respostas = List.of(new FeedbackRespostaDTO());

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(criarUsuario(idUsuario, 1));
            Mockito.when(feedbackRepositorio
                            .findByUsuario_IdUsuarioAndDataHoraGreaterThanEqualOrderByDataHoraDesc(idUsuario, inicio))
                    .thenReturn(feedbacks);
            Mockito.when(feedbackMapeador.paraRespostas(feedbacks)).thenReturn(respostas);

            List<FeedbackRespostaDTO> resultado = feedbackService.listarFeedbacks(idUsuario, dataInicio, null);

            // Then
            Assertions.assertEquals(respostas, resultado);
        }

        @Test
        @DisplayName("5.2.3 Deve listar por usuário e data final")
        void deveListarPorUsuarioEDataFinal() {
            // Given
            Integer idUsuario = 1;
            List<Feedback> feedbacks = List.of(new Feedback());
            List<FeedbackRespostaDTO> respostas = List.of(new FeedbackRespostaDTO());

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(criarUsuario(idUsuario, 1));
            Mockito.when(feedbackRepositorio
                            .findByUsuario_IdUsuarioAndDataHoraLessThanOrderByDataHoraDesc(idUsuario, fimExclusivo))
                    .thenReturn(feedbacks);
            Mockito.when(feedbackMapeador.paraRespostas(feedbacks)).thenReturn(respostas);

            List<FeedbackRespostaDTO> resultado = feedbackService.listarFeedbacks(idUsuario, null, dataFim);

            // Then
            Assertions.assertEquals(respostas, resultado);
        }

        @Test
        @DisplayName("5.2.4 Deve listar somente por usuário")
        void deveListarSomentePorUsuario() {
            // Given
            Integer idUsuario = 1;
            List<Feedback> feedbacks = List.of(new Feedback());
            List<FeedbackRespostaDTO> respostas = List.of(new FeedbackRespostaDTO());

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(criarUsuario(idUsuario, 1));
            Mockito.when(feedbackRepositorio.findByUsuario_IdUsuarioOrderByDataHoraDesc(idUsuario))
                    .thenReturn(feedbacks);
            Mockito.when(feedbackMapeador.paraRespostas(feedbacks)).thenReturn(respostas);

            List<FeedbackRespostaDTO> resultado = feedbackService.listarFeedbacks(idUsuario, null, null);

            // Then
            Assertions.assertEquals(respostas, resultado);
        }

        @Test
        @DisplayName("5.2.5 Deve listar por data inicial e data final")
        void deveListarPorPeriodo() {
            // Given
            List<Feedback> feedbacks = List.of(new Feedback());
            List<FeedbackRespostaDTO> respostas = List.of(new FeedbackRespostaDTO());

            // When
            Mockito.when(feedbackRepositorio
                            .findByDataHoraGreaterThanEqualAndDataHoraLessThanOrderByDataHoraDesc(inicio, fimExclusivo))
                    .thenReturn(feedbacks);
            Mockito.when(feedbackMapeador.paraRespostas(feedbacks)).thenReturn(respostas);

            List<FeedbackRespostaDTO> resultado = feedbackService.listarFeedbacks(null, dataInicio, dataFim);

            // Then
            Assertions.assertEquals(respostas, resultado);
            Mockito.verifyNoInteractions(usuarioRepositorio);
        }

        @Test
        @DisplayName("5.2.6 Deve listar somente por data inicial")
        void deveListarSomentePorDataInicial() {
            // Given
            List<Feedback> feedbacks = List.of(new Feedback());
            List<FeedbackRespostaDTO> respostas = List.of(new FeedbackRespostaDTO());

            // When
            Mockito.when(feedbackRepositorio.findByDataHoraGreaterThanEqualOrderByDataHoraDesc(inicio))
                    .thenReturn(feedbacks);
            Mockito.when(feedbackMapeador.paraRespostas(feedbacks)).thenReturn(respostas);

            List<FeedbackRespostaDTO> resultado = feedbackService.listarFeedbacks(null, dataInicio, null);

            // Then
            Assertions.assertEquals(respostas, resultado);
        }

        @Test
        @DisplayName("5.2.7 Deve listar somente por data final")
        void deveListarSomentePorDataFinal() {
            // Given
            List<Feedback> feedbacks = List.of(new Feedback());
            List<FeedbackRespostaDTO> respostas = List.of(new FeedbackRespostaDTO());

            // When
            Mockito.when(feedbackRepositorio.findByDataHoraLessThanOrderByDataHoraDesc(fimExclusivo))
                    .thenReturn(feedbacks);
            Mockito.when(feedbackMapeador.paraRespostas(feedbacks)).thenReturn(respostas);

            List<FeedbackRespostaDTO> resultado = feedbackService.listarFeedbacks(null, null, dataFim);

            // Then
            Assertions.assertEquals(respostas, resultado);
        }

        @Test
        @DisplayName("5.2.8 Deve listar todos quando não houver filtros")
        void deveListarTodosSemFiltros() {
            // Given
            List<Feedback> feedbacks = List.of(new Feedback(), new Feedback());
            List<FeedbackRespostaDTO> respostas = List.of(new FeedbackRespostaDTO(), new FeedbackRespostaDTO());

            // When
            Mockito.when(feedbackRepositorio.findAllByOrderByDataHoraDesc()).thenReturn(feedbacks);
            Mockito.when(feedbackMapeador.paraRespostas(feedbacks)).thenReturn(respostas);

            List<FeedbackRespostaDTO> resultado = feedbackService.listarFeedbacks(null, null, null);

            // Then
            Assertions.assertEquals(2, resultado.size());
            Assertions.assertEquals(respostas, resultado);
        }

        @Test
        @DisplayName("5.2.9 Deve lançar 400 quando data inicial for posterior à data final")
        void deveLancarBadRequestQuandoDataInicialPosteriorADataFinal() {
            // Given
            LocalDate inicioInvalido = LocalDate.of(2026, 2, 1);
            LocalDate fimInvalido = LocalDate.of(2026, 1, 1);

            // When
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> feedbackService.listarFeedbacks(null, inicioInvalido, fimInvalido));

            // Then
            Assertions.assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
            Assertions.assertEquals("A data inicial não pode ser posterior à data final.", exception.getReason());
            Mockito.verifyNoInteractions(feedbackRepositorio);
            Mockito.verifyNoInteractions(usuarioRepositorio);
        }

        @Test
        @DisplayName("5.2.10 Deve lançar 404 quando usuário filtrado não existir")
        void deveLancarNotFoundQuandoUsuarioNaoExistir() {
            // Given
            Integer idUsuario = 99;

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(null);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> feedbackService.listarFeedbacks(idUsuario, null, null));

            Assertions.assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
            Assertions.assertEquals("Usuário não encontrado.", exception.getReason());
            Mockito.verifyNoInteractions(feedbackRepositorio);
        }
    }
}
