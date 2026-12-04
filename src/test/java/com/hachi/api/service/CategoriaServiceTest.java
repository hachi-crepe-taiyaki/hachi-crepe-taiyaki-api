package com.hachi.api.service;

import com.hachi.api.DTO.CategoriaCadastroDTO;
import com.hachi.api.DTO.CategoriaRespostaDTO;
import com.hachi.api.Entity.Categoria;
import com.hachi.api.Repository.CategoriaRepository;
import com.hachi.api.Repository.ProdutoRepository;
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

import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
@DisplayName("2. Categoria Service Testes")
class CategoriaServiceTest {

    @Mock
    private CategoriaRepository categoriaRepositorio;
    @Mock
    private ProdutoRepository produtoRepositorio;
    @Mock
    private com.hachi.api.Service.AutorizacaoAdminService autorizacaoAdminService;

    @InjectMocks
    private com.hachi.api.Service.CategoriaService categoriaService;

    // Método auxiliar só para não repetir a criação da categoria em todo teste
    private Categoria criarCategoria(Integer id, String nome, String descricao) {
        Categoria categoria = new Categoria();
        categoria.setIdCategoria(id);
        categoria.setNome(nome);
        categoria.setDescricao(descricao);
        return categoria;
    }

    // Simula o caso em que o usuário NÃO é administrador
    private void simularUsuarioSemPermissao(Integer idUsuario) {
        Mockito.doThrow(new ResponseStatusException(HttpStatus.FORBIDDEN,
                        "Apenas administradores podem editar o cardápio."))
                .when(autorizacaoAdminService).validarAdministrador(idUsuario);
    }

    @Nested
    @DisplayName("2.1 Cenários método listarCategorias")
    class ListarCategoriasTest {

        @Test
        @DisplayName("2.1.1 Deve listar todas as categorias")
        void deveListarCategoriasComSucesso() {
            // Given
            Categoria doces = criarCategoria(1, "Doces", "Crepes doces");
            Categoria salgados = criarCategoria(2, "Salgados", null);

            // When
            Mockito.when(categoriaRepositorio.findAll()).thenReturn(List.of(doces, salgados));
            List<CategoriaRespostaDTO> resultado = categoriaService.listarCategorias();

            // Then
            Assertions.assertEquals(2, resultado.size());
            Assertions.assertEquals(1, resultado.get(0).getIdCategoria());
            Assertions.assertEquals("Doces", resultado.get(0).getNome());
            Assertions.assertEquals("Crepes doces", resultado.get(0).getDescricao());
            Assertions.assertEquals(2, resultado.get(1).getIdCategoria());
            Assertions.assertEquals("Salgados", resultado.get(1).getNome());
            Assertions.assertNull(resultado.get(1).getDescricao());
        }

        @Test
        @DisplayName("2.1.2 Deve retornar lista vazia quando não houver categorias")
        void deveRetornarListaVaziaQuandoNaoHouverCategorias() {
            // When
            Mockito.when(categoriaRepositorio.findAll()).thenReturn(List.of());
            List<CategoriaRespostaDTO> resultado = categoriaService.listarCategorias();

            // Then
            Assertions.assertTrue(resultado.isEmpty());
        }
    }

    @Nested
    @DisplayName("2.2 Cenários método buscarCategoria")
    class BuscarCategoriaTest {

        @Test
        @DisplayName("2.2.1 Deve buscar categoria por id")
        void deveBuscarCategoriaComSucesso() {
            // Given
            Integer id = 1;
            Categoria categoria = criarCategoria(id, "Doces", "Crepes doces");

            // When
            Mockito.when(categoriaRepositorio.findById(id)).thenReturn(Optional.of(categoria));
            CategoriaRespostaDTO resultado = categoriaService.buscarCategoria(id);

            // Then
            Assertions.assertEquals(1, resultado.getIdCategoria());
            Assertions.assertEquals("Doces", resultado.getNome());
            Assertions.assertEquals("Crepes doces", resultado.getDescricao());
        }

        @Test
        @DisplayName("2.2.2 Deve lançar 404 quando categoria não for encontrada")
        void deveLancarNotFoundQuandoCategoriaNaoEncontrada() {
            // Given
            Integer id = 99;

            // When
            Mockito.when(categoriaRepositorio.findById(id)).thenReturn(Optional.empty());

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> categoriaService.buscarCategoria(id));

            Assertions.assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
            Assertions.assertEquals("Categoria não encontrada.", exception.getReason());
        }
    }

    @Nested
    @DisplayName("2.3 Cenários método cadastrarCategoria")
    class CadastrarCategoriaTest {

        @Test
        @DisplayName("2.3.1 Deve cadastrar categoria com sucesso")
        void deveCadastrarCategoriaComSucesso() {
            // Given
            Integer idUsuario = 1;

            CategoriaCadastroDTO dto = new CategoriaCadastroDTO();
            dto.setNome("  Bebidas ");
            dto.setDescricao("Cafés e frappes");

            Categoria categoriaSalva = criarCategoria(3, "Bebidas", "Cafés e frappes");

            // When
            Mockito.when(categoriaRepositorio.save(Mockito.any(Categoria.class))).thenReturn(categoriaSalva);
            CategoriaRespostaDTO resultado = categoriaService.cadastrarCategoria(dto, idUsuario);

            // Then
            Assertions.assertEquals(3, resultado.getIdCategoria());
            Assertions.assertEquals("Bebidas", resultado.getNome());
            Assertions.assertEquals("Cafés e frappes", resultado.getDescricao());
            Mockito.verify(autorizacaoAdminService, Mockito.times(1)).validarAdministrador(idUsuario);
            Mockito.verify(categoriaRepositorio, Mockito.times(1)).save(Mockito.any(Categoria.class));
        }

        @Test
        @DisplayName("2.3.2 Não deve cadastrar quando usuário não for administrador")
        void deveLancarForbiddenQuandoUsuarioNaoForAdministrador() {
            // Given
            Integer idUsuario = 2;

            CategoriaCadastroDTO dto = new CategoriaCadastroDTO();
            dto.setNome("Bebidas");

            // When
            simularUsuarioSemPermissao(idUsuario);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> categoriaService.cadastrarCategoria(dto, idUsuario));

            Assertions.assertEquals(HttpStatus.FORBIDDEN, exception.getStatusCode());
            Mockito.verifyNoInteractions(categoriaRepositorio);
        }
    }

    @Nested
    @DisplayName("2.4 Cenários método atualizarCategoria")
    class AtualizarCategoriaTest {

        @Test
        @DisplayName("2.4.1 Deve atualizar categoria removendo espaços e descrição em branco")
        void deveAtualizarCategoriaComSucesso() {
            // Given
            Integer id = 1;
            Integer idUsuario = 1;

            Categoria categoria = criarCategoria(id, "Antigo", "Descrição antiga");

            CategoriaCadastroDTO dto = new CategoriaCadastroDTO();
            dto.setNome("  Novo Nome ");
            dto.setDescricao("   ");

            // When
            Mockito.when(categoriaRepositorio.findById(id)).thenReturn(Optional.of(categoria));
            Mockito.when(categoriaRepositorio.save(categoria)).thenReturn(categoria);
            CategoriaRespostaDTO resultado = categoriaService.atualizarCategoria(id, dto, idUsuario);

            // Then
            Assertions.assertEquals("Novo Nome", resultado.getNome());
            Assertions.assertNull(resultado.getDescricao());
            Mockito.verify(autorizacaoAdminService, Mockito.times(1)).validarAdministrador(idUsuario);
            Mockito.verify(categoriaRepositorio, Mockito.times(1)).save(categoria);
        }

        @Test
        @DisplayName("2.4.2 Deve lançar 404 quando categoria não for encontrada")
        void deveLancarNotFoundQuandoCategoriaNaoEncontrada() {
            // Given
            Integer id = 99;
            Integer idUsuario = 1;

            CategoriaCadastroDTO dto = new CategoriaCadastroDTO();
            dto.setNome("Qualquer");

            // When
            Mockito.when(categoriaRepositorio.findById(id)).thenReturn(Optional.empty());

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> categoriaService.atualizarCategoria(id, dto, idUsuario));

            Assertions.assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
            Assertions.assertEquals("Categoria não encontrada.", exception.getReason());
            Mockito.verify(categoriaRepositorio, Mockito.never()).save(Mockito.any(Categoria.class));
        }

        @Test
        @DisplayName("2.4.3 Não deve atualizar quando usuário não for administrador")
        void deveLancarForbiddenQuandoUsuarioNaoForAdministrador() {
            // Given
            Integer id = 1;
            Integer idUsuario = 2;

            CategoriaCadastroDTO dto = new CategoriaCadastroDTO();
            dto.setNome("Qualquer");

            // When
            simularUsuarioSemPermissao(idUsuario);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> categoriaService.atualizarCategoria(id, dto, idUsuario));

            Assertions.assertEquals(HttpStatus.FORBIDDEN, exception.getStatusCode());
            Mockito.verifyNoInteractions(categoriaRepositorio);
        }
    }

    @Nested
    @DisplayName("2.5 Cenários método excluirCategoria")
    class ExcluirCategoriaTest {

        @Test
        @DisplayName("2.5.1 Deve excluir categoria sem produtos vinculados")
        void deveExcluirCategoriaComSucesso() {
            // Given
            Integer id = 1;
            Integer idUsuario = 1;
            Categoria categoria = criarCategoria(id, "Doces", null);

            // When
            Mockito.when(categoriaRepositorio.findById(id)).thenReturn(Optional.of(categoria));
            Mockito.when(produtoRepositorio.existsByCategoria_IdCategoria(id)).thenReturn(false);

            // Then
            Assertions.assertDoesNotThrow(() -> categoriaService.excluirCategoria(id, idUsuario));
            Mockito.verify(autorizacaoAdminService, Mockito.times(1)).validarAdministrador(idUsuario);
            Mockito.verify(categoriaRepositorio, Mockito.times(1)).delete(categoria);
        }

        @Test
        @DisplayName("2.5.2 Deve lançar 409 quando categoria tiver produtos vinculados")
        void deveLancarConflictQuandoCategoriaTiverProdutos() {
            // Given
            Integer id = 1;
            Integer idUsuario = 1;
            Categoria categoria = criarCategoria(id, "Doces", null);

            // When
            Mockito.when(categoriaRepositorio.findById(id)).thenReturn(Optional.of(categoria));
            Mockito.when(produtoRepositorio.existsByCategoria_IdCategoria(id)).thenReturn(true);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> categoriaService.excluirCategoria(id, idUsuario));

            Assertions.assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());
            Assertions.assertEquals("Não é possível excluir uma categoria que possui produtos vinculados.",
                    exception.getReason());
            Mockito.verify(categoriaRepositorio, Mockito.never()).delete(categoria);
        }

        @Test
        @DisplayName("2.5.3 Deve lançar 404 quando categoria não for encontrada")
        void deveLancarNotFoundQuandoCategoriaNaoEncontrada() {
            // Given
            Integer id = 99;
            Integer idUsuario = 1;

            // When
            Mockito.when(categoriaRepositorio.findById(id)).thenReturn(Optional.empty());

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> categoriaService.excluirCategoria(id, idUsuario));

            Assertions.assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
            Assertions.assertEquals("Categoria não encontrada.", exception.getReason());
        }

        @Test
        @DisplayName("2.5.4 Não deve excluir quando usuário não for administrador")
        void deveLancarForbiddenQuandoUsuarioNaoForAdministrador() {
            // Given
            Integer id = 1;
            Integer idUsuario = 2;

            // When
            simularUsuarioSemPermissao(idUsuario);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> categoriaService.excluirCategoria(id, idUsuario));

            Assertions.assertEquals(HttpStatus.FORBIDDEN, exception.getStatusCode());
            Mockito.verifyNoInteractions(categoriaRepositorio);
            Mockito.verifyNoInteractions(produtoRepositorio);
        }
    }
}
