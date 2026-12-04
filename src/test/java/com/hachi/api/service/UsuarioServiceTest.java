package com.hachi.api.service;

import com.hachi.api.DTO.LoginDTO;
import com.hachi.api.DTO.ResultadoLoginDTO;
import com.hachi.api.DTO.UsuarioAtualizacaoDTO;
import com.hachi.api.DTO.UsuarioCadastroDTO;
import com.hachi.api.DTO.UsuarioRespostaDTO;
import com.hachi.api.Entity.Usuario;
import com.hachi.api.Mapper.UsuarioMapper;
import com.hachi.api.Repository.UsuarioRepository;
import com.hachi.api.config.GerenciadorTokenJwt;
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
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@ExtendWith(MockitoExtension.class)
@DisplayName("8. Usuário Service Testes")
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository repositorio;
    @Mock
    private PasswordEncoder codificadorSenha;
    @Mock
    private UsuarioMapper mapeador;
    @Mock
    private GerenciadorTokenJwt gerenciadorTokenJwt;

    @InjectMocks
    private com.hachi.api.Service.UsuarioService usuarioService;

    private Usuario criarUsuario(Integer id, Integer status, Integer funcao) {
        Usuario usuario = new Usuario();
        usuario.setIdUsuario(id);
        usuario.setNome("Nome Antigo");
        usuario.setEmail("antigo@email.com");
        usuario.setSenha("hash-antigo");
        usuario.setTelefone("11911111111");
        usuario.setStatusUsuario(status);
        usuario.setFuncao(funcao);
        usuario.setSelos(5);
        usuario.setAtualizadoEm(LocalDateTime.of(2026, 1, 1, 10, 0));
        return usuario;
    }

    private UsuarioRespostaDTO criarResposta(Integer id, String nome, String email) {
        UsuarioRespostaDTO resposta = new UsuarioRespostaDTO();
        resposta.setIdUsuario(id);
        resposta.setNome(nome);
        resposta.setEmail(email);
        return resposta;
    }

    @Nested
    @DisplayName("8.1 Cenários método cadastrarUsuario")
    class CadastrarUsuarioTest {

        @Test
        @DisplayName("8.1.1 Deve cadastrar usuário com sucesso")
        void deveCadastrarUsuarioComSucesso() {
            // Given
            UsuarioCadastroDTO dto = new UsuarioCadastroDTO();
            dto.setNome("  Richard Araújo ");
            dto.setEmail("  Richard@Email.com ");
            dto.setSenha("senha123");
            dto.setTelefone("11999999999");
            dto.setCidade("São Paulo");
            dto.setRegiao("Zona Sul");

            Usuario usuarioSalvo = criarUsuario(1, 1, 0);
            UsuarioRespostaDTO resposta = criarResposta(1, "Richard Araújo", "richard@email.com");

            // When
            // O service faz o trim do e-mail antes de consultar
            Mockito.when(repositorio.countByEmailIgnoreCase("Richard@Email.com")).thenReturn(0L);
            Mockito.when(codificadorSenha.encode("senha123")).thenReturn("hash-da-senha");
            Mockito.when(repositorio.save(Mockito.any(Usuario.class))).thenReturn(usuarioSalvo);
            Mockito.when(mapeador.paraResposta(usuarioSalvo)).thenReturn(resposta);

            UsuarioRespostaDTO resultado = usuarioService.cadastrarUsuario(dto);

            // Then
            Assertions.assertEquals(1, resultado.getIdUsuario());
            Assertions.assertEquals("Richard Araújo", resultado.getNome());
            Assertions.assertEquals("richard@email.com", resultado.getEmail());
            Mockito.verify(codificadorSenha, Mockito.times(1)).encode("senha123");
            Mockito.verify(repositorio, Mockito.times(1)).save(Mockito.any(Usuario.class));
        }

        @Test
        @DisplayName("8.1.2 Deve lançar 409 quando e-mail já estiver cadastrado")
        void deveLancarConflictQuandoEmailJaCadastrado() {
            // Given
            UsuarioCadastroDTO dto = new UsuarioCadastroDTO();
            dto.setNome("Richard");
            dto.setEmail("richard@email.com");
            dto.setSenha("senha123");

            // When
            Mockito.when(repositorio.countByEmailIgnoreCase("richard@email.com")).thenReturn(1L);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> usuarioService.cadastrarUsuario(dto));

            Assertions.assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());
            Assertions.assertEquals("Este e-mail já está cadastrado.", exception.getReason());
            Mockito.verifyNoInteractions(codificadorSenha);
            Mockito.verify(repositorio, Mockito.never()).save(Mockito.any(Usuario.class));
        }
    }

    @Nested
    @DisplayName("8.2 Cenários método autenticarUsuario")
    class AutenticarUsuarioTest {

        @Test
        @DisplayName("8.2.1 Deve autenticar usuário e gerar token")
        void deveAutenticarUsuarioComSucesso() {
            // Given
            LoginDTO dto = new LoginDTO();
            dto.setEmail("  richard@email.com ");
            dto.setSenha("senha123");

            Usuario usuario = criarUsuario(1, 1, 0);
            usuario.setEmail("richard@email.com");
            usuario.setSenha("hash-da-senha");
            UsuarioRespostaDTO resposta = criarResposta(1, "Richard", "richard@email.com");

            // When
            Mockito.when(repositorio.findByEmailIgnoreCase("richard@email.com")).thenReturn(usuario);
            Mockito.when(codificadorSenha.matches("senha123", "hash-da-senha")).thenReturn(true);
            Mockito.when(gerenciadorTokenJwt.gerarToken(1, "richard@email.com", 0)).thenReturn("token-jwt");
            Mockito.when(mapeador.paraResposta(usuario)).thenReturn(resposta);

            ResultadoLoginDTO resultado = usuarioService.autenticarUsuario(dto);

            // Then
            Assertions.assertEquals("token-jwt", resultado.getToken());
            Assertions.assertEquals(1, resultado.getUsuario().getIdUsuario());
            Assertions.assertEquals("richard@email.com", resultado.getUsuario().getEmail());
        }

        @Test
        @DisplayName("8.2.2 Deve lançar 401 quando e-mail não for encontrado")
        void deveLancarUnauthorizedQuandoEmailNaoEncontrado() {
            // Given
            LoginDTO dto = new LoginDTO();
            dto.setEmail("naoexiste@email.com");
            dto.setSenha("senha123");

            // When
            Mockito.when(repositorio.findByEmailIgnoreCase("naoexiste@email.com")).thenReturn(null);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> usuarioService.autenticarUsuario(dto));

            Assertions.assertEquals(HttpStatus.UNAUTHORIZED, exception.getStatusCode());
            Assertions.assertEquals("E-mail ou senha inválidos.", exception.getReason());
            Mockito.verifyNoInteractions(gerenciadorTokenJwt);
        }

        @Test
        @DisplayName("8.2.3 Deve lançar 401 quando senha estiver incorreta")
        void deveLancarUnauthorizedQuandoSenhaIncorreta() {
            // Given
            LoginDTO dto = new LoginDTO();
            dto.setEmail("richard@email.com");
            dto.setSenha("senhaErrada");

            Usuario usuario = criarUsuario(1, 1, 0);

            // When
            Mockito.when(repositorio.findByEmailIgnoreCase("richard@email.com")).thenReturn(usuario);
            Mockito.when(codificadorSenha.matches("senhaErrada", "hash-antigo")).thenReturn(false);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> usuarioService.autenticarUsuario(dto));

            Assertions.assertEquals(HttpStatus.UNAUTHORIZED, exception.getStatusCode());
            Assertions.assertEquals("E-mail ou senha inválidos.", exception.getReason());
            Mockito.verifyNoInteractions(gerenciadorTokenJwt);
        }

        @Test
        @DisplayName("8.2.4 Deve lançar 401 quando usuário estiver inativo")
        void deveLancarUnauthorizedQuandoUsuarioInativo() {
            // Given
            LoginDTO dto = new LoginDTO();
            dto.setEmail("richard@email.com");
            dto.setSenha("senha123");

            Usuario usuarioInativo = criarUsuario(1, 0, 0);

            // When
            Mockito.when(repositorio.findByEmailIgnoreCase("richard@email.com")).thenReturn(usuarioInativo);
            Mockito.when(codificadorSenha.matches("senha123", "hash-antigo")).thenReturn(true);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> usuarioService.autenticarUsuario(dto));

            Assertions.assertEquals(HttpStatus.UNAUTHORIZED, exception.getStatusCode());
            Assertions.assertEquals("E-mail ou senha inválidos.", exception.getReason());
            Mockito.verifyNoInteractions(gerenciadorTokenJwt);
        }
    }

    @Nested
    @DisplayName("8.3 Cenários método listarUsuarios")
    class ListarUsuariosTest {

        @Test
        @DisplayName("8.3.1 Deve listar usuários removendo espaços dos filtros")
        void deveListarUsuariosComFiltros() {
            // Given
            LocalDate dtNasc = LocalDate.of(2000, 5, 20);
            Usuario ana = criarUsuario(1, 1, 0);
            Usuario ana2 = criarUsuario(2, 1, 0);
            UsuarioRespostaDTO respostaAna = criarResposta(1, "Ana", "ana@email.com");
            UsuarioRespostaDTO respostaAna2 = criarResposta(2, "Ana Maria", "ana2@email.com");

            // When
            Mockito.when(repositorio.buscarComFiltros("ana@email.com", "1199", dtNasc, "São Paulo", "Zona Sul", "Ana"))
                    .thenReturn(List.of(ana, ana2));
            Mockito.when(mapeador.paraResposta(ana)).thenReturn(respostaAna);
            Mockito.when(mapeador.paraResposta(ana2)).thenReturn(respostaAna2);

            List<UsuarioRespostaDTO> resultado = usuarioService.listarUsuarios(
                    " ana@email.com ", " 1199 ", dtNasc, " São Paulo ", " Zona Sul ", " Ana ");

            // Then
            Assertions.assertEquals(2, resultado.size());
            Assertions.assertEquals("Ana", resultado.get(0).getNome());
            Assertions.assertEquals("Ana Maria", resultado.get(1).getNome());
        }

        @Test
        @DisplayName("8.3.2 Deve transformar filtros em branco em nulo")
        void deveTransformarFiltrosEmBrancoEmNulo() {
            // Given
            Usuario usuario = criarUsuario(1, 1, 0);
            UsuarioRespostaDTO resposta = criarResposta(1, "Ana", "ana@email.com");

            // When
            Mockito.when(repositorio.buscarComFiltros(null, null, null, null, null, null))
                    .thenReturn(List.of(usuario));
            Mockito.when(mapeador.paraResposta(usuario)).thenReturn(resposta);

            List<UsuarioRespostaDTO> resultado = usuarioService.listarUsuarios("", "   ", null, "  ", null, "");

            // Then
            Assertions.assertEquals(1, resultado.size());
            Mockito.verify(repositorio, Mockito.times(1))
                    .buscarComFiltros(null, null, null, null, null, null);
        }

        @Test
        @DisplayName("8.3.3 Deve retornar lista vazia quando nenhum usuário atender aos filtros")
        void deveRetornarListaVazia() {
            // When
            Mockito.when(repositorio.buscarComFiltros(null, null, null, "Curitiba", null, null))
                    .thenReturn(List.of());

            List<UsuarioRespostaDTO> resultado = usuarioService.listarUsuarios(null, null, null, "Curitiba", null, null);

            // Then
            Assertions.assertTrue(resultado.isEmpty());
        }
    }

    @Nested
    @DisplayName("8.4 Cenários método atualizarUsuario")
    class AtualizarUsuarioTest {

        @Test
        @DisplayName("8.4.1 Deve atualizar a própria conta sem alterar função, status e selos")
        void deveAtualizarPropriaContaComSucesso() {
            // Given
            Integer id = 1;
            Usuario usuario = criarUsuario(id, 1, 0);
            LocalDateTime dataAntiga = usuario.getAtualizadoEm();

            UsuarioAtualizacaoDTO dto = new UsuarioAtualizacaoDTO();
            dto.setNome("  Novo Nome ");
            dto.setEmail("  Novo@Email.com ");
            dto.setSenha("novaSenha123");
            dto.setTelefone("11922222222");
            dto.setDtNasc(LocalDate.of(2000, 5, 20));
            dto.setCidade("São Paulo");
            dto.setRegiao("Zona Sul");

            UsuarioRespostaDTO resposta = criarResposta(id, "Novo Nome", "novo@email.com");

            // When
            Mockito.when(repositorio.findByIdUsuario(id)).thenReturn(usuario);
            Mockito.when(repositorio.countByEmailIgnoreCaseAndIdUsuarioNot("Novo@Email.com", id)).thenReturn(0L);
            Mockito.when(codificadorSenha.encode("novaSenha123")).thenReturn("hash-novo");
            Mockito.when(repositorio.save(usuario)).thenReturn(usuario);
            Mockito.when(mapeador.paraResposta(usuario)).thenReturn(resposta);

            UsuarioRespostaDTO resultado = usuarioService.atualizarUsuario(id, dto, id, false);

            // Then
            Assertions.assertEquals("Novo Nome", resultado.getNome());
            Assertions.assertEquals("Novo Nome", usuario.getNome());
            Assertions.assertEquals("novo@email.com", usuario.getEmail());
            Assertions.assertEquals("hash-novo", usuario.getSenha());
            Assertions.assertEquals("11922222222", usuario.getTelefone());
            Assertions.assertEquals(LocalDate.of(2000, 5, 20), usuario.getDtNasc());
            Assertions.assertEquals("São Paulo", usuario.getCidade());
            Assertions.assertEquals("Zona Sul", usuario.getRegiao());
            Assertions.assertNotEquals(dataAntiga, usuario.getAtualizadoEm());
            // Estes campos não podem ser alterados por esse método
            Assertions.assertEquals(0, usuario.getFuncao());
            Assertions.assertEquals(1, usuario.getStatusUsuario());
            Assertions.assertEquals(5, usuario.getSelos());
            Mockito.verify(repositorio, Mockito.times(1)).save(usuario);
        }

        @Test
        @DisplayName("8.4.2 Deve permitir que administrador atualize a conta de outro usuário")
        void deveAtualizarContaDeOutroUsuarioQuandoAdministrador() {
            // Given
            Integer idAlvo = 2;
            Integer idAdmin = 1;
            Usuario usuario = criarUsuario(idAlvo, 1, 0);

            UsuarioAtualizacaoDTO dto = new UsuarioAtualizacaoDTO();
            dto.setNome("Nome Corrigido");

            UsuarioRespostaDTO resposta = criarResposta(idAlvo, "Nome Corrigido", "antigo@email.com");

            // When
            Mockito.when(repositorio.findByIdUsuario(idAlvo)).thenReturn(usuario);
            Mockito.when(repositorio.save(usuario)).thenReturn(usuario);
            Mockito.when(mapeador.paraResposta(usuario)).thenReturn(resposta);

            UsuarioRespostaDTO resultado = usuarioService.atualizarUsuario(idAlvo, dto, idAdmin, true);

            // Then
            Assertions.assertEquals("Nome Corrigido", resultado.getNome());
            Assertions.assertEquals("Nome Corrigido", usuario.getNome());
        }

        @Test
        @DisplayName("8.4.3 Deve alterar somente os campos informados")
        void deveAlterarSomenteCamposInformados() {
            // Given
            Integer id = 1;
            Usuario usuario = criarUsuario(id, 1, 0);

            UsuarioAtualizacaoDTO dto = new UsuarioAtualizacaoDTO();
            dto.setTelefone("11933333333");

            // When
            Mockito.when(repositorio.findByIdUsuario(id)).thenReturn(usuario);
            Mockito.when(repositorio.save(usuario)).thenReturn(usuario);
            usuarioService.atualizarUsuario(id, dto, id, false);

            // Then
            Assertions.assertEquals("11933333333", usuario.getTelefone());
            Assertions.assertEquals("Nome Antigo", usuario.getNome());
            Assertions.assertEquals("antigo@email.com", usuario.getEmail());
            Assertions.assertEquals("hash-antigo", usuario.getSenha());
        }

        @Test
        @DisplayName("8.4.4 Não deve alterar a senha quando ela estiver em branco")
        void naoDeveAlterarSenhaQuandoEmBranco() {
            // Given
            Integer id = 1;
            Usuario usuario = criarUsuario(id, 1, 0);

            UsuarioAtualizacaoDTO dto = new UsuarioAtualizacaoDTO();
            dto.setSenha("   ");

            // When
            Mockito.when(repositorio.findByIdUsuario(id)).thenReturn(usuario);
            Mockito.when(repositorio.save(usuario)).thenReturn(usuario);
            usuarioService.atualizarUsuario(id, dto, id, false);

            // Then
            Assertions.assertEquals("hash-antigo", usuario.getSenha());
            Mockito.verifyNoInteractions(codificadorSenha);
        }

        @Test
        @DisplayName("8.4.5 Deve lançar 403 quando não administrador alterar outra conta")
        void deveLancarForbiddenQuandoAlterarOutraConta() {
            // Given
            Integer idAlvo = 2;
            Integer idAutenticado = 1;
            UsuarioAtualizacaoDTO dto = new UsuarioAtualizacaoDTO();
            dto.setNome("Qualquer");

            // When
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> usuarioService.atualizarUsuario(idAlvo, dto, idAutenticado, false));

            // Then
            Assertions.assertEquals(HttpStatus.FORBIDDEN, exception.getStatusCode());
            Assertions.assertEquals("Você só pode alterar os dados da sua própria conta.", exception.getReason());
            Mockito.verifyNoInteractions(repositorio);
        }

        @Test
        @DisplayName("8.4.6 Deve lançar 404 quando usuário não for encontrado")
        void deveLancarNotFoundQuandoUsuarioNaoEncontrado() {
            // Given
            Integer id = 99;
            UsuarioAtualizacaoDTO dto = new UsuarioAtualizacaoDTO();
            dto.setNome("Qualquer");

            // When
            Mockito.when(repositorio.findByIdUsuario(id)).thenReturn(null);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> usuarioService.atualizarUsuario(id, dto, id, false));

            Assertions.assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
            Assertions.assertEquals("Usuário não encontrado.", exception.getReason());
            Mockito.verify(repositorio, Mockito.never()).save(Mockito.any(Usuario.class));
        }

        @Test
        @DisplayName("8.4.7 Deve lançar 400 quando nome estiver em branco")
        void deveLancarBadRequestQuandoNomeEmBranco() {
            // Given
            Integer id = 1;
            Usuario usuario = criarUsuario(id, 1, 0);
            UsuarioAtualizacaoDTO dto = new UsuarioAtualizacaoDTO();
            dto.setNome("   ");

            // When
            Mockito.when(repositorio.findByIdUsuario(id)).thenReturn(usuario);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> usuarioService.atualizarUsuario(id, dto, id, false));

            Assertions.assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
            Assertions.assertEquals("O nome não pode ficar vazio.", exception.getReason());
            Assertions.assertEquals("Nome Antigo", usuario.getNome());
            Mockito.verify(repositorio, Mockito.never()).save(usuario);
        }

        @Test
        @DisplayName("8.4.8 Deve lançar 400 quando e-mail estiver em branco")
        void deveLancarBadRequestQuandoEmailEmBranco() {
            // Given
            Integer id = 1;
            Usuario usuario = criarUsuario(id, 1, 0);
            UsuarioAtualizacaoDTO dto = new UsuarioAtualizacaoDTO();
            dto.setEmail("   ");

            // When
            Mockito.when(repositorio.findByIdUsuario(id)).thenReturn(usuario);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> usuarioService.atualizarUsuario(id, dto, id, false));

            Assertions.assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
            Assertions.assertEquals("O e-mail não pode ficar vazio.", exception.getReason());
            Assertions.assertEquals("antigo@email.com", usuario.getEmail());
            Mockito.verify(repositorio, Mockito.never()).save(usuario);
        }

        @Test
        @DisplayName("8.4.9 Deve lançar 409 quando e-mail já pertencer a outro usuário")
        void deveLancarConflictQuandoEmailPertencerAOutroUsuario() {
            // Given
            Integer id = 1;
            Usuario usuario = criarUsuario(id, 1, 0);
            UsuarioAtualizacaoDTO dto = new UsuarioAtualizacaoDTO();
            dto.setEmail("outro@email.com");

            // When
            Mockito.when(repositorio.findByIdUsuario(id)).thenReturn(usuario);
            Mockito.when(repositorio.countByEmailIgnoreCaseAndIdUsuarioNot("outro@email.com", id)).thenReturn(1L);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> usuarioService.atualizarUsuario(id, dto, id, false));

            Assertions.assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());
            Assertions.assertEquals("Este e-mail já está cadastrado.", exception.getReason());
            Assertions.assertEquals("antigo@email.com", usuario.getEmail());
            Mockito.verify(repositorio, Mockito.never()).save(usuario);
        }
    }

    @Nested
    @DisplayName("8.5 Cenários método excluirUsuario")
    class ExcluirUsuarioTest {

        @Test
        @DisplayName("8.5.1 Deve fazer exclusão lógica da própria conta")
        void deveExcluirPropriaContaLogicamente() {
            // Given
            Integer id = 1;
            Usuario usuario = criarUsuario(id, 1, 0);
            LocalDateTime dataAntiga = usuario.getAtualizadoEm();

            // When
            Mockito.when(repositorio.findByIdUsuario(id)).thenReturn(usuario);

            Assertions.assertDoesNotThrow(() -> usuarioService.excluirUsuario(id, id, false));

            // Then
            // Exclusão lógica: o usuário continua no banco, só muda o status para 0
            Assertions.assertEquals(0, usuario.getStatusUsuario());
            Assertions.assertNotEquals(dataAntiga, usuario.getAtualizadoEm());
            Assertions.assertEquals(5, usuario.getSelos());
            Mockito.verify(repositorio, Mockito.times(1)).save(usuario);
            Mockito.verify(repositorio, Mockito.never()).delete(usuario);
        }

        @Test
        @DisplayName("8.5.2 Deve permitir que administrador exclua a conta de outro usuário")
        void deveExcluirContaDeOutroUsuarioQuandoAdministrador() {
            // Given
            Integer idAlvo = 2;
            Integer idAdmin = 1;
            Usuario usuario = criarUsuario(idAlvo, 1, 0);

            // When
            Mockito.when(repositorio.findByIdUsuario(idAlvo)).thenReturn(usuario);

            Assertions.assertDoesNotThrow(() -> usuarioService.excluirUsuario(idAlvo, idAdmin, true));

            // Then
            Assertions.assertEquals(0, usuario.getStatusUsuario());
            Mockito.verify(repositorio, Mockito.times(1)).save(usuario);
        }

        @Test
        @DisplayName("8.5.3 Deve lançar 403 quando não administrador excluir outra conta")
        void deveLancarForbiddenQuandoExcluirOutraConta() {
            // Given
            Integer idAlvo = 2;
            Integer idAutenticado = 1;

            // When
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> usuarioService.excluirUsuario(idAlvo, idAutenticado, false));

            // Then
            Assertions.assertEquals(HttpStatus.FORBIDDEN, exception.getStatusCode());
            Assertions.assertEquals("Você só pode excluir a sua própria conta.", exception.getReason());
            Mockito.verifyNoInteractions(repositorio);
        }

        @Test
        @DisplayName("8.5.4 Deve lançar 404 quando usuário não for encontrado")
        void deveLancarNotFoundQuandoUsuarioNaoEncontrado() {
            // Given
            Integer id = 99;

            // When
            Mockito.when(repositorio.findByIdUsuario(id)).thenReturn(null);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> usuarioService.excluirUsuario(id, id, false));

            Assertions.assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
            Assertions.assertEquals("Usuário não encontrado.", exception.getReason());
            Mockito.verify(repositorio, Mockito.never()).save(Mockito.any(Usuario.class));
        }
    }
}
