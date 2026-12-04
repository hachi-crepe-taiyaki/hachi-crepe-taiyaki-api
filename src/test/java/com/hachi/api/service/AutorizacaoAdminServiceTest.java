package com.hachi.api.service;

import com.hachi.api.Entity.Usuario;
import com.hachi.api.Repository.UsuarioRepository;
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

@ExtendWith(MockitoExtension.class)
@DisplayName("1. Autorização Admin Service Testes")
class AutorizacaoAdminServiceTest {

    // Dublê do repository (nada de banco de dados)
    @Mock
    private UsuarioRepository usuarioRepositorio;

    @InjectMocks
    private com.hachi.api.Service.AutorizacaoAdminService autorizacaoAdminService;

    @Nested
    @DisplayName("1.1 Cenários método validarAdministrador")
    class ValidarAdministradorTest {

        @Test
        @DisplayName("1.1.1 Deve validar administrador ativo sem lançar exception")
        void deveValidarAdministradorAtivoComSucesso() {
            // Given
            Integer idUsuario = 1;

            Usuario admin = new Usuario();
            admin.setIdUsuario(idUsuario);
            admin.setStatusUsuario(1);
            admin.setFuncao(2);

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(admin);

            // Then
            Assertions.assertDoesNotThrow(() -> autorizacaoAdminService.validarAdministrador(idUsuario));
            Mockito.verify(usuarioRepositorio, Mockito.times(1)).findByIdUsuario(idUsuario);
        }

        @Test
        @DisplayName("1.1.2 Deve lançar 401 quando id do usuário autenticado for nulo")
        void deveLancarUnauthorizedQuandoIdNulo() {
            // Given
            Integer idUsuario = null;

            // When
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> autorizacaoAdminService.validarAdministrador(idUsuario));

            // Then
            Assertions.assertEquals(HttpStatus.UNAUTHORIZED, exception.getStatusCode());
            Assertions.assertEquals("É necessário estar autenticado para gerenciar o cardápio.", exception.getReason());
            Mockito.verifyNoInteractions(usuarioRepositorio);
        }

        @Test
        @DisplayName("1.1.3 Deve lançar 401 quando usuário não existir")
        void deveLancarUnauthorizedQuandoUsuarioNaoExistir() {
            // Given
            Integer idUsuario = 99;

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(null);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> autorizacaoAdminService.validarAdministrador(idUsuario));

            Assertions.assertEquals(HttpStatus.UNAUTHORIZED, exception.getStatusCode());
            Assertions.assertEquals("O usuário autenticado não existe ou está inativo.", exception.getReason());
        }

        @Test
        @DisplayName("1.1.4 Deve lançar 401 quando usuário estiver inativo")
        void deveLancarUnauthorizedQuandoUsuarioInativo() {
            // Given
            Integer idUsuario = 1;

            Usuario adminInativo = new Usuario();
            adminInativo.setIdUsuario(idUsuario);
            adminInativo.setStatusUsuario(0);
            adminInativo.setFuncao(2);

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(adminInativo);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> autorizacaoAdminService.validarAdministrador(idUsuario));

            Assertions.assertEquals(HttpStatus.UNAUTHORIZED, exception.getStatusCode());
            Assertions.assertEquals("O usuário autenticado não existe ou está inativo.", exception.getReason());
        }

        // 0 = cliente e 1 = funcionário: nenhum dos dois pode editar o cardápio
        @ParameterizedTest
        @DisplayName("1.1.5 Deve lançar 403 quando usuário não for administrador")
        @CsvSource({"0", "1"})
        void deveLancarForbiddenQuandoNaoForAdministrador(Integer funcao) {
            // Given
            Integer idUsuario = 1;

            Usuario usuario = new Usuario();
            usuario.setIdUsuario(idUsuario);
            usuario.setStatusUsuario(1);
            usuario.setFuncao(funcao);

            // When
            Mockito.when(usuarioRepositorio.findByIdUsuario(idUsuario)).thenReturn(usuario);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> autorizacaoAdminService.validarAdministrador(idUsuario));

            Assertions.assertEquals(HttpStatus.FORBIDDEN, exception.getStatusCode());
            Assertions.assertEquals("Apenas administradores podem editar o cardápio.", exception.getReason());
        }
    }
}
