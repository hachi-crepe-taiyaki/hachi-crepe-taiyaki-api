package com.hachi.api.service;

import com.hachi.api.Entity.Codigo;
import com.hachi.api.Entity.ResgateSelo;
import com.hachi.api.Entity.Usuario;
import com.hachi.api.Repository.CodigoRepository;
import com.hachi.api.Repository.ResgateSeloRepository;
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

import java.time.LocalDateTime;

@ExtendWith(MockitoExtension.class)
@DisplayName("7. Resgate Selo Service Testes")
class ResgateSeloServiceTest {

    @Mock
    private UsuarioRepository usuarioRepositorio;
    @Mock
    private CodigoRepository codigoRepositorio;
    @Mock
    private ResgateSeloRepository resgateSeloRepositorio;

    @InjectMocks
    private com.hachi.api.Service.ResgateSeloService resgateSeloService;

    private Usuario criarUsuario(Integer id, Integer status, Integer selos) {
        Usuario usuario = new Usuario();
        usuario.setIdUsuario(id);
        usuario.setStatusUsuario(status);
        usuario.setSelos(selos);
        return usuario;
    }

    private Codigo criarCodigo(String texto, Integer statusScan) {
        Codigo codigo = new Codigo();
        codigo.setCodigo(texto);
        codigo.setStatusScan(statusScan);
        return codigo;
    }

    @Nested
    @DisplayName("7.1 Cenários método resgatarSelo")
    class ResgatarSeloTest {

        @Test
        @DisplayName("7.1.1 Deve resgatar selo com sucesso")
        void deveResgatarSeloComSucesso() {
            // Given
            Integer idUsuario = 1;
            Usuario usuario = criarUsuario(idUsuario, 1, 3);
            Codigo codigo = criarCodigo("ABC123", 0);

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(usuario);
            Mockito.when(codigoRepositorio.findByCodigoIgnoreCase("ABC123")).thenReturn(codigo);

            Assertions.assertDoesNotThrow(() -> resgateSeloService.resgatarSelo(idUsuario, idUsuario, "ABC123"));

            // Then
            Assertions.assertEquals(4, usuario.getSelos());
            Assertions.assertEquals(1, codigo.getStatusScan());
            Mockito.verify(resgateSeloRepositorio, Mockito.times(1)).save(Mockito.any(ResgateSelo.class));
            Mockito.verify(usuarioRepositorio, Mockito.times(1)).save(usuario);
            Mockito.verify(codigoRepositorio, Mockito.times(1)).save(codigo);
        }

        @Test
        @DisplayName("7.1.2 Deve ignorar espaços ao redor do código informado")
        void deveRemoverEspacosDoCodigoInformado() {
            // Given
            Integer idUsuario = 1;
            Usuario usuario = criarUsuario(idUsuario, 1, 0);
            Codigo codigo = criarCodigo("ABC123", 0);

            // When
            // O service só faz o trim; a comparação sem diferenciar maiúsculas é feita pelo repository
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(usuario);
            Mockito.when(codigoRepositorio.findByCodigoIgnoreCase("abc123")).thenReturn(codigo);

            Assertions.assertDoesNotThrow(() -> resgateSeloService.resgatarSelo(idUsuario, idUsuario, "  abc123  "));

            // Then
            Assertions.assertEquals(1, usuario.getSelos());
            Assertions.assertEquals(1, codigo.getStatusScan());
        }

        @Test
        @DisplayName("7.1.3 Deve começar do zero quando usuário tiver selos nulos")
        void deveSomarSeloQuandoSelosNulos() {
            // Given
            Integer idUsuario = 1;
            Usuario usuario = criarUsuario(idUsuario, 1, null);
            Codigo codigo = criarCodigo("ABC123", 0);

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(usuario);
            Mockito.when(codigoRepositorio.findByCodigoIgnoreCase("ABC123")).thenReturn(codigo);
            resgateSeloService.resgatarSelo(idUsuario, idUsuario, "ABC123");

            // Then
            Assertions.assertEquals(1, usuario.getSelos());
        }

        @Test
        @DisplayName("7.1.4 Não deve alterar a data de atualização dos dados pessoais")
        void naoDeveAlterarAtualizadoEm() {
            // Given
            Integer idUsuario = 1;
            LocalDateTime dataAtualizacao = LocalDateTime.of(2026, 1, 1, 10, 0);
            Usuario usuario = criarUsuario(idUsuario, 1, 2);
            usuario.setAtualizadoEm(dataAtualizacao);
            Codigo codigo = criarCodigo("ABC123", 0);

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(usuario);
            Mockito.when(codigoRepositorio.findByCodigoIgnoreCase("ABC123")).thenReturn(codigo);
            resgateSeloService.resgatarSelo(idUsuario, idUsuario, "ABC123");

            // Then
            Assertions.assertEquals(dataAtualizacao, usuario.getAtualizadoEm());
        }

        @Test
        @DisplayName("7.1.5 Deve lançar 409 quando código já tiver sido utilizado")
        void deveLancarConflictQuandoCodigoJaUtilizado() {
            // Given
            Integer idUsuario = 1;
            Usuario usuario = criarUsuario(idUsuario, 1, 3);
            Codigo codigoUsado = criarCodigo("ABC123", 1);

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(usuario);
            Mockito.when(codigoRepositorio.findByCodigoIgnoreCase("ABC123")).thenReturn(codigoUsado);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> resgateSeloService.resgatarSelo(idUsuario, idUsuario, "ABC123"));

            Assertions.assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());
            Assertions.assertEquals("Este código já foi utilizado.", exception.getReason());
            Assertions.assertEquals(3, usuario.getSelos());
            Mockito.verifyNoInteractions(resgateSeloRepositorio);
            Mockito.verify(usuarioRepositorio, Mockito.never()).save(usuario);
            Mockito.verify(codigoRepositorio, Mockito.never()).save(codigoUsado);
        }

        @Test
        @DisplayName("7.1.6 Deve lançar 404 quando código não for encontrado")
        void deveLancarNotFoundQuandoCodigoNaoEncontrado() {
            // Given
            Integer idUsuario = 1;
            Usuario usuario = criarUsuario(idUsuario, 1, 3);

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(usuario);
            Mockito.when(codigoRepositorio.findByCodigoIgnoreCase("XXXXXX")).thenReturn(null);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> resgateSeloService.resgatarSelo(idUsuario, idUsuario, "XXXXXX"));

            Assertions.assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
            Assertions.assertEquals("Código de selo não encontrado.", exception.getReason());
            Mockito.verifyNoInteractions(resgateSeloRepositorio);
        }

        @Test
        @DisplayName("7.1.7 Deve lançar 400 quando código for nulo")
        void deveLancarBadRequestQuandoCodigoNulo() {
            // Given
            Integer idUsuario = 1;
            Usuario usuario = criarUsuario(idUsuario, 1, 3);

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(usuario);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> resgateSeloService.resgatarSelo(idUsuario, idUsuario, null));

            Assertions.assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
            Assertions.assertEquals("O código do selo é obrigatório.", exception.getReason());
            Mockito.verifyNoInteractions(codigoRepositorio);
        }

        @Test
        @DisplayName("7.1.8 Deve lançar 400 quando código estiver em branco")
        void deveLancarBadRequestQuandoCodigoEmBranco() {
            // Given
            Integer idUsuario = 1;
            Usuario usuario = criarUsuario(idUsuario, 1, 3);

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(usuario);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> resgateSeloService.resgatarSelo(idUsuario, idUsuario, "   "));

            Assertions.assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
            Assertions.assertEquals("O código do selo é obrigatório.", exception.getReason());
            Mockito.verifyNoInteractions(codigoRepositorio);
        }

        @Test
        @DisplayName("7.1.9 Deve lançar 403 quando tentar resgatar para outra conta")
        void deveLancarForbiddenQuandoIdsDiferentes() {
            // Given
            Integer idAutenticado = 1;
            Integer idSolicitado = 2;

            // When
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> resgateSeloService.resgatarSelo(idAutenticado, idSolicitado, "ABC123"));

            // Then
            Assertions.assertEquals(HttpStatus.FORBIDDEN, exception.getStatusCode());
            Assertions.assertEquals("Você só pode resgatar selos para a sua própria conta.", exception.getReason());
            Mockito.verifyNoInteractions(usuarioRepositorio);
            Mockito.verifyNoInteractions(codigoRepositorio);
            Mockito.verifyNoInteractions(resgateSeloRepositorio);
        }

        @Test
        @DisplayName("7.1.10 Deve lançar 403 quando id autenticado for nulo")
        void deveLancarForbiddenQuandoIdAutenticadoNulo() {
            // Given
            Integer idAutenticado = null;
            Integer idSolicitado = 1;

            // When
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> resgateSeloService.resgatarSelo(idAutenticado, idSolicitado, "ABC123"));

            // Then
            Assertions.assertEquals(HttpStatus.FORBIDDEN, exception.getStatusCode());
            Mockito.verifyNoInteractions(usuarioRepositorio);
        }

        @Test
        @DisplayName("7.1.11 Deve lançar 403 quando id solicitado for nulo")
        void deveLancarForbiddenQuandoIdSolicitadoNulo() {
            // Given
            Integer idAutenticado = 1;
            Integer idSolicitado = null;

            // When
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> resgateSeloService.resgatarSelo(idAutenticado, idSolicitado, "ABC123"));

            // Then
            Assertions.assertEquals(HttpStatus.FORBIDDEN, exception.getStatusCode());
            Mockito.verifyNoInteractions(usuarioRepositorio);
        }

        @Test
        @DisplayName("7.1.12 Deve lançar 404 quando usuário não for encontrado")
        void deveLancarNotFoundQuandoUsuarioNaoEncontrado() {
            // Given
            Integer idUsuario = 1;

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(null);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> resgateSeloService.resgatarSelo(idUsuario, idUsuario, "ABC123"));

            Assertions.assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
            Assertions.assertEquals("Usuário não encontrado ou inativo.", exception.getReason());
            Mockito.verifyNoInteractions(codigoRepositorio);
        }

        @Test
        @DisplayName("7.1.13 Deve lançar 404 quando usuário estiver inativo")
        void deveLancarNotFoundQuandoUsuarioInativo() {
            // Given
            Integer idUsuario = 1;
            Usuario usuarioInativo = criarUsuario(idUsuario, 0, 3);

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(usuarioInativo);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> resgateSeloService.resgatarSelo(idUsuario, idUsuario, "ABC123"));

            Assertions.assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
            Mockito.verifyNoInteractions(codigoRepositorio);
        }
    }
}
