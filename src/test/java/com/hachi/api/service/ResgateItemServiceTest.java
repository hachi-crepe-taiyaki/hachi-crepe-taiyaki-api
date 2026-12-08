package com.hachi.api.service;

import com.hachi.api.Entity.ResgateItem;
import com.hachi.api.Entity.Usuario;
import com.hachi.api.Service.ResgateItemEvent;
import com.hachi.api.Repository.ResgateItemRepository;
import com.hachi.api.Repository.UsuarioRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

@ExtendWith(MockitoExtension.class)
@DisplayName("6. Resgate Item Service Testes")
class ResgateItemServiceTest {

    @Mock
    private UsuarioRepository usuarioRepositorio;
    @Mock
    private ResgateItemRepository resgateItemRepositorio;
    @Mock
    private ApplicationEventPublisher publicadorEventos;

    @InjectMocks
    private com.hachi.api.Service.ResgateItemService resgateItemService;

    private Usuario criarUsuario(Integer id, Integer status, Integer selos) {
        Usuario usuario = new Usuario();
        usuario.setIdUsuario(id);
        usuario.setStatusUsuario(status);
        usuario.setSelos(selos);
        return usuario;
    }

    @Nested
    @DisplayName("6.1 Cenários método resgatarItem")
    class ResgatarItemTest {

        // selosAntes, selosDepois (o resgate sempre desconta exatamente 12)
        @ParameterizedTest
        @DisplayName("6.1.1 Deve resgatar item e descontar 12 selos")
        @CsvSource({"12,0", "13,1", "30,18"})
        void deveResgatarItemComSucesso(Integer selosAntes, Integer selosDepois) {
            // Given
            Integer idUsuario = 1;
            Usuario usuario = criarUsuario(idUsuario, 1, selosAntes);

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(usuario);

            Assertions.assertDoesNotThrow(() -> resgateItemService.resgatarItem(idUsuario, idUsuario));

            // Then
            Assertions.assertEquals(selosAntes, usuario.getSelos());
            ArgumentCaptor<ResgateItemEvent> eventoCaptor = ArgumentCaptor.forClass(ResgateItemEvent.class);
            Mockito.verify(publicadorEventos, Mockito.times(1)).publishEvent(eventoCaptor.capture());
            Assertions.assertSame(usuario, eventoCaptor.getValue().getUsuario());

            // Os dois ouvintes processam o mesmo evento publicado pelo serviço.
            resgateItemService.registrarResgateItem(eventoCaptor.getValue());
            resgateItemService.descontarSelosUsuario(eventoCaptor.getValue());

            Assertions.assertEquals(selosDepois, usuario.getSelos());
            Mockito.verify(resgateItemRepositorio, Mockito.times(1)).save(Mockito.any(ResgateItem.class));
            Mockito.verify(usuarioRepositorio, Mockito.times(1)).save(usuario);
        }

        @Test
        @DisplayName("6.1.2 Não deve alterar a data de atualização dos dados pessoais")
        void naoDeveAlterarAtualizadoEm() {
            // Given
            Integer idUsuario = 1;
            LocalDateTime dataAtualizacao = LocalDateTime.of(2026, 1, 1, 10, 0);
            Usuario usuario = criarUsuario(idUsuario, 1, 12);
            usuario.setAtualizadoEm(dataAtualizacao);

            // When
            ResgateItemEvent evento = new ResgateItemEvent(usuario);
            resgateItemService.descontarSelosUsuario(evento);

            // Then
            Assertions.assertEquals(0, usuario.getSelos());
            Assertions.assertEquals(dataAtualizacao, usuario.getAtualizadoEm());
            Mockito.verify(usuarioRepositorio, Mockito.times(1)).save(usuario);
        }

        @Test
        @DisplayName("6.1.3 Deve lançar 409 quando usuário tiver menos de 12 selos")
        void deveLancarConflictQuandoSelosInsuficientes() {
            // Given
            Integer idUsuario = 1;
            Usuario usuario = criarUsuario(idUsuario, 1, 11);

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(usuario);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> resgateItemService.resgatarItem(idUsuario, idUsuario));

            Assertions.assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());
            Assertions.assertEquals("Você precisa de pelo menos 12 selos para resgatar um item.", exception.getReason());
            Assertions.assertEquals(11, usuario.getSelos());
            Mockito.verifyNoInteractions(resgateItemRepositorio);
            Mockito.verifyNoInteractions(publicadorEventos);
            Mockito.verify(usuarioRepositorio, Mockito.never()).save(usuario);
        }

        @Test
        @DisplayName("6.1.4 Deve lançar 409 quando usuário não tiver selos (nulo)")
        void deveLancarConflictQuandoSelosNulos() {
            // Given
            Integer idUsuario = 1;
            Usuario usuario = criarUsuario(idUsuario, 1, null);

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(usuario);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> resgateItemService.resgatarItem(idUsuario, idUsuario));

            Assertions.assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());
            Mockito.verifyNoInteractions(resgateItemRepositorio);
            Mockito.verifyNoInteractions(publicadorEventos);
        }

        @Test
        @DisplayName("6.1.5 Deve lançar 403 quando tentar resgatar para outra conta")
        void deveLancarForbiddenQuandoIdsDiferentes() {
            // Given
            Integer idAutenticado = 1;
            Integer idSolicitado = 2;

            // When
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> resgateItemService.resgatarItem(idAutenticado, idSolicitado));

            // Then
            Assertions.assertEquals(HttpStatus.FORBIDDEN, exception.getStatusCode());
            Assertions.assertEquals("Você só pode resgatar um item para a sua própria conta.", exception.getReason());
            Mockito.verifyNoInteractions(usuarioRepositorio);
            Mockito.verifyNoInteractions(publicadorEventos);
            Mockito.verifyNoInteractions(resgateItemRepositorio);
        }

        @Test
        @DisplayName("6.1.6 Deve lançar 403 quando id autenticado for nulo")
        void deveLancarForbiddenQuandoIdAutenticadoNulo() {
            // Given
            Integer idAutenticado = null;
            Integer idSolicitado = 1;

            // When
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> resgateItemService.resgatarItem(idAutenticado, idSolicitado));

            // Then
            Assertions.assertEquals(HttpStatus.FORBIDDEN, exception.getStatusCode());
            Mockito.verifyNoInteractions(usuarioRepositorio);
            Mockito.verifyNoInteractions(publicadorEventos);
        }

        @Test
        @DisplayName("6.1.7 Deve lançar 403 quando id solicitado for nulo")
        void deveLancarForbiddenQuandoIdSolicitadoNulo() {
            // Given
            Integer idAutenticado = 1;
            Integer idSolicitado = null;

            // When
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> resgateItemService.resgatarItem(idAutenticado, idSolicitado));

            // Then
            Assertions.assertEquals(HttpStatus.FORBIDDEN, exception.getStatusCode());
            Mockito.verifyNoInteractions(usuarioRepositorio);
            Mockito.verifyNoInteractions(publicadorEventos);
        }

        @Test
        @DisplayName("6.1.8 Deve lançar 404 quando usuário não for encontrado")
        void deveLancarNotFoundQuandoUsuarioNaoEncontrado() {
            // Given
            Integer idUsuario = 1;

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(null);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> resgateItemService.resgatarItem(idUsuario, idUsuario));

            Assertions.assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
            Assertions.assertEquals("Usuário não encontrado ou inativo.", exception.getReason());
            Mockito.verifyNoInteractions(resgateItemRepositorio);
            Mockito.verifyNoInteractions(publicadorEventos);
        }

        @Test
        @DisplayName("6.1.9 Deve lançar 404 quando usuário estiver inativo")
        void deveLancarNotFoundQuandoUsuarioInativo() {
            // Given
            Integer idUsuario = 1;
            Usuario usuarioInativo = criarUsuario(idUsuario, 0, 20);

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(usuarioInativo);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> resgateItemService.resgatarItem(idUsuario, idUsuario));

            Assertions.assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
            Assertions.assertEquals(20, usuarioInativo.getSelos());
            Mockito.verifyNoInteractions(resgateItemRepositorio);
            Mockito.verifyNoInteractions(publicadorEventos);
        }
    }

    @Nested
    @DisplayName("6.2 Cenários dos ouvintes do evento ResgateItemEvent")
    class OuvintesEventoResgateItemTest {

        @Test
        @DisplayName("6.2.1 Deve registrar resgate_item quando evento for recebido")
        void deveRegistrarResgateItemAoReceberEvento() {
            // Given
            Usuario usuario = criarUsuario(1, 1, 12);
            ResgateItemEvent evento = new ResgateItemEvent(usuario);

            // When
            resgateItemService.registrarResgateItem(evento);

            // Then
            ArgumentCaptor<ResgateItem> resgateCaptor = ArgumentCaptor.forClass(ResgateItem.class);
            Mockito.verify(resgateItemRepositorio, Mockito.times(1)).save(resgateCaptor.capture());
            Assertions.assertSame(usuario, resgateCaptor.getValue().getUsuario());
            Assertions.assertNotNull(resgateCaptor.getValue().getDataResgate());
            Mockito.verifyNoInteractions(usuarioRepositorio);
        }

        @Test
        @DisplayName("6.2.2 Deve descontar 12 selos quando evento for recebido")
        void deveDescontarSelosAoReceberEvento() {
            // Given
            Usuario usuario = criarUsuario(1, 1, 15);
            LocalDateTime dataAtualizacao = LocalDateTime.of(2026, 1, 1, 10, 0);
            usuario.setAtualizadoEm(dataAtualizacao);
            ResgateItemEvent evento = new ResgateItemEvent(usuario);

            // When
            resgateItemService.descontarSelosUsuario(evento);

            // Then
            Assertions.assertEquals(3, usuario.getSelos());
            Assertions.assertEquals(dataAtualizacao, usuario.getAtualizadoEm());
            Mockito.verify(usuarioRepositorio, Mockito.times(1)).save(usuario);
            Mockito.verifyNoInteractions(resgateItemRepositorio);
        }
    }
}
