package com.hachi.api.service;

import com.hachi.api.DTO.CodigoRespostaDTO;
import com.hachi.api.Entity.Codigo;
import com.hachi.api.Entity.Usuario;
import com.hachi.api.Mapper.CodigoMapper;
import com.hachi.api.Repository.CodigoRepository;
import com.hachi.api.Repository.UsuarioRepository;
import com.hachi.api.util.GeradorCodigo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;

@ExtendWith(MockitoExtension.class)
@DisplayName("4. Código Service Testes")
class CodigoServiceTest {

    @Mock
    private CodigoRepository codigoRepositorio;
    @Mock
    private UsuarioRepository usuarioRepositorio;
    @Mock
    private GeradorCodigo geradorCodigo;
    @Mock
    private CodigoMapper mapeador;

    @InjectMocks
    private com.hachi.api.Service.CodigoService codigoService;

    private Usuario criarUsuario(Integer id, Integer status, Integer funcao) {
        Usuario usuario = new Usuario();
        usuario.setIdUsuario(id);
        usuario.setStatusUsuario(status);
        usuario.setFuncao(funcao);
        return usuario;
    }

    @Nested
    @DisplayName("4.1 Cenários método gerarCodigo")
    class GerarCodigoTest {

        @Test
        @DisplayName("4.1.1 Deve gerar código com sucesso para funcionário ativo")
        void deveGerarCodigoComSucesso() {
            // Given
            Integer idUsuario = 1;
            BigDecimal valor = new BigDecimal("45.00");
            Usuario funcionario = criarUsuario(idUsuario, 1, 1);

            Codigo codigoSalvo = new Codigo();
            codigoSalvo.setIdCodigos(10);
            codigoSalvo.setCodigo("ABC123");
            codigoSalvo.setStatusScan(0);
            codigoSalvo.setValor(valor);

            CodigoRespostaDTO resposta = new CodigoRespostaDTO(10, "ABC123", 0, valor);

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(funcionario);
            Mockito.when(geradorCodigo.gerarCodigo()).thenReturn("ABC123");
            Mockito.when(codigoRepositorio.existsByCodigoIgnoreCase("ABC123")).thenReturn(false);
            Mockito.when(codigoRepositorio.save(Mockito.any(Codigo.class))).thenReturn(codigoSalvo);
            Mockito.when(mapeador.paraResposta(codigoSalvo)).thenReturn(resposta);

            CodigoRespostaDTO resultado = codigoService.gerarCodigo(idUsuario, valor);

            // Then
            Assertions.assertEquals(10, resultado.getIdCodigos());
            Assertions.assertEquals("ABC123", resultado.getCodigo());
            Assertions.assertEquals(0, resultado.getStatusScan());
            Assertions.assertEquals(new BigDecimal("45.00"), resultado.getValor());
            Mockito.verify(codigoRepositorio, Mockito.times(1)).save(Mockito.any(Codigo.class));
        }

        @Test
        @DisplayName("4.1.2 Deve gerar outro código quando o primeiro já existir")
        void deveGerarNovoCodigoQuandoPrimeiroJaExistir() {
            // Given
            Integer idUsuario = 1;
            BigDecimal valor = new BigDecimal("50.00");
            Usuario funcionario = criarUsuario(idUsuario, 1, 1);

            Codigo codigoSalvo = new Codigo();
            codigoSalvo.setCodigo("BBBBBB");
            codigoSalvo.setStatusScan(0);

            CodigoRespostaDTO resposta = new CodigoRespostaDTO(11, "BBBBBB", 0, valor);

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(funcionario);
            // Primeira chamada devolve AAAAAA, segunda devolve BBBBBB
            Mockito.when(geradorCodigo.gerarCodigo()).thenReturn("AAAAAA", "BBBBBB");
            Mockito.when(codigoRepositorio.existsByCodigoIgnoreCase("AAAAAA")).thenReturn(true);
            Mockito.when(codigoRepositorio.existsByCodigoIgnoreCase("BBBBBB")).thenReturn(false);
            Mockito.when(codigoRepositorio.save(Mockito.any(Codigo.class))).thenReturn(codigoSalvo);
            Mockito.when(mapeador.paraResposta(codigoSalvo)).thenReturn(resposta);

            CodigoRespostaDTO resultado = codigoService.gerarCodigo(idUsuario, valor);

            // Then
            Assertions.assertEquals("BBBBBB", resultado.getCodigo());
            Mockito.verify(geradorCodigo, Mockito.times(2)).gerarCodigo();
            Mockito.verify(codigoRepositorio, Mockito.times(1)).save(Mockito.any(Codigo.class));
        }

        @Test
        @DisplayName("4.1.3 Deve lançar 503 quando não conseguir gerar código único")
        void deveLancarServiceUnavailableQuandoNaoGerarCodigoUnico() {
            // Given
            Integer idUsuario = 1;
            BigDecimal valor = new BigDecimal("50.00");
            Usuario funcionario = criarUsuario(idUsuario, 1, 1);

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(funcionario);
            Mockito.when(geradorCodigo.gerarCodigo()).thenReturn("AAAAAA");
            Mockito.when(codigoRepositorio.existsByCodigoIgnoreCase("AAAAAA")).thenReturn(true);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> codigoService.gerarCodigo(idUsuario, valor));

            Assertions.assertEquals(HttpStatus.SERVICE_UNAVAILABLE, exception.getStatusCode());
            Assertions.assertEquals("Não foi possível gerar um código único. Tente novamente.", exception.getReason());
            // O limite do service é de 100 tentativas
            Mockito.verify(geradorCodigo, Mockito.times(100)).gerarCodigo();
            Mockito.verify(codigoRepositorio, Mockito.never()).save(Mockito.any(Codigo.class));
        }

        @Test
        @DisplayName("4.1.4 Deve lançar 401 quando id do usuário autenticado for nulo")
        void deveLancarUnauthorizedQuandoIdNulo() {
            // Given
            Integer idUsuario = null;
            BigDecimal valor = new BigDecimal("50.00");

            // When
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> codigoService.gerarCodigo(idUsuario, valor));

            // Then
            Assertions.assertEquals(HttpStatus.UNAUTHORIZED, exception.getStatusCode());
            Assertions.assertEquals("É necessário estar autenticado para gerar um código.", exception.getReason());
            Mockito.verifyNoInteractions(usuarioRepositorio);
            Mockito.verifyNoInteractions(codigoRepositorio);
        }

        @Test
        @DisplayName("4.1.5 Deve lançar 401 quando usuário não existir")
        void deveLancarUnauthorizedQuandoUsuarioNaoExistir() {
            // Given
            Integer idUsuario = 99;
            BigDecimal valor = new BigDecimal("50.00");

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(null);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> codigoService.gerarCodigo(idUsuario, valor));

            Assertions.assertEquals(HttpStatus.UNAUTHORIZED, exception.getStatusCode());
            Assertions.assertEquals("A conta não existe ou está inativa.", exception.getReason());
            Mockito.verifyNoInteractions(codigoRepositorio);
        }

        @Test
        @DisplayName("4.1.6 Deve lançar 401 quando usuário estiver inativo")
        void deveLancarUnauthorizedQuandoUsuarioInativo() {
            // Given
            Integer idUsuario = 1;
            BigDecimal valor = new BigDecimal("50.00");
            Usuario funcionarioInativo = criarUsuario(idUsuario, 0, 1);

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(funcionarioInativo);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> codigoService.gerarCodigo(idUsuario, valor));

            Assertions.assertEquals(HttpStatus.UNAUTHORIZED, exception.getStatusCode());
            Assertions.assertEquals("A conta não existe ou está inativa.", exception.getReason());
            Mockito.verifyNoInteractions(codigoRepositorio);
        }

        // 0 = cliente e 2 = administrador: só o funcionário (1) pode gerar código
        @ParameterizedTest
        @DisplayName("4.1.7 Deve lançar 403 quando usuário não for funcionário")
        @CsvSource({"0", "2"})
        void deveLancarForbiddenQuandoUsuarioNaoForFuncionario(Integer funcao) {
            // Given
            Integer idUsuario = 1;
            BigDecimal valor = new BigDecimal("50.00");
            Usuario usuario = criarUsuario(idUsuario, 1, funcao);

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(usuario);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> codigoService.gerarCodigo(idUsuario, valor));

            Assertions.assertEquals(HttpStatus.FORBIDDEN, exception.getStatusCode());
            Assertions.assertEquals("Somente funcionários podem gerar códigos.", exception.getReason());
            Mockito.verifyNoInteractions(geradorCodigo);
            Mockito.verifyNoInteractions(codigoRepositorio);
        }
    }
}
