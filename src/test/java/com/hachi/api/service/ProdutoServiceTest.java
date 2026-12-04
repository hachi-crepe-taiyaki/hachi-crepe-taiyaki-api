package com.hachi.api.service;

import com.hachi.api.DTO.ProdutoCadastroDTO;
import com.hachi.api.DTO.ProdutoRespostaDTO;
import com.hachi.api.Entity.Categoria;
import com.hachi.api.Entity.Produto;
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

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
@DisplayName("3. Produto Service Testes")
class ProdutoServiceTest {

    @Mock
    private ProdutoRepository produtoRepositorio;
    @Mock
    private CategoriaRepository categoriaRepositorio;
    @Mock
    private com.hachi.api.Service.AutorizacaoAdminService autorizacaoAdminService;

    @InjectMocks
    private com.hachi.api.Service.ProdutoService produtoService;

    private Categoria criarCategoria(Integer id, String nome) {
        Categoria categoria = new Categoria();
        categoria.setIdCategoria(id);
        categoria.setNome(nome);
        return categoria;
    }

    private Produto criarProduto(Integer id, String nome, String preco, Categoria categoria) {
        Produto produto = new Produto();
        produto.setIdProduto(id);
        produto.setNome(nome);
        produto.setPreco(new BigDecimal(preco));
        produto.setDisponivel(1);
        produto.setCategoria(categoria);
        return produto;
    }

    private ProdutoCadastroDTO criarDto(Integer idCategoria) {
        ProdutoCadastroDTO dto = new ProdutoCadastroDTO();
        dto.setNome("  Taiyaki de Anko ");
        dto.setDescricao("   ");
        dto.setPreco(new BigDecimal("18.90"));
        dto.setImagemUrl(null);
        dto.setDisponivel(1);
        dto.setIdCategoria(idCategoria);
        return dto;
    }

    private void simularUsuarioSemPermissao(Integer idUsuario) {
        Mockito.doThrow(new ResponseStatusException(HttpStatus.FORBIDDEN,
                        "Apenas administradores podem editar o cardápio."))
                .when(autorizacaoAdminService).validarAdministrador(idUsuario);
    }

    @Nested
    @DisplayName("3.1 Cenários método listarProdutos")
    class ListarProdutosTest {

        @Test
        @DisplayName("3.1.1 Deve listar produtos com os dados da categoria")
        void deveListarProdutosComSucesso() {
            // Given
            Categoria doces = criarCategoria(1, "Doces");
            Produto taiyaki = criarProduto(10, "Taiyaki", "15.00", doces);
            Produto crepe = criarProduto(11, "Crepe", "22.50", doces);

            // When
            Mockito.when(produtoRepositorio.findAllByOrderByNomeAsc()).thenReturn(List.of(crepe, taiyaki));
            List<ProdutoRespostaDTO> resultado = produtoService.listarProdutos();

            // Then
            Assertions.assertEquals(2, resultado.size());
            Assertions.assertEquals("Crepe", resultado.get(0).getNome());
            Assertions.assertEquals(new BigDecimal("22.50"), resultado.getFirst().getPreco());
            Assertions.assertEquals(1, resultado.get(0).getIdCategoria());
            Assertions.assertEquals("Doces", resultado.get(0).getNomeCategoria());
            Assertions.assertEquals("Taiyaki", resultado.get(1).getNome());
        }

        @Test
        @DisplayName("3.1.2 Deve retornar lista vazia quando não houver produtos")
        void deveRetornarListaVaziaQuandoNaoHouverProdutos() {
            // When
            Mockito.when(produtoRepositorio.findAllByOrderByNomeAsc()).thenReturn(List.of());
            List<ProdutoRespostaDTO> resultado = produtoService.listarProdutos();

            // Then
            Assertions.assertTrue(resultado.isEmpty());
        }
    }

    @Nested
    @DisplayName("3.2 Cenários método buscarProduto")
    class BuscarProdutoTest {

        @Test
        @DisplayName("3.2.1 Deve buscar produto por id")
        void deveBuscarProdutoComSucesso() {
            // Given
            Integer id = 10;
            Categoria doces = criarCategoria(1, "Doces");
            Produto taiyaki = criarProduto(id, "Taiyaki", "15.00", doces);

            // When
            Mockito.when(produtoRepositorio.findById(id)).thenReturn(Optional.of(taiyaki));
            ProdutoRespostaDTO resultado = produtoService.buscarProduto(id);

            // Then
            Assertions.assertEquals(10, resultado.getIdProduto());
            Assertions.assertEquals("Taiyaki", resultado.getNome());
            Assertions.assertEquals(new BigDecimal("15.00"), resultado.getPreco());
            Assertions.assertEquals(1, resultado.getDisponivel());
            Assertions.assertEquals(1, resultado.getIdCategoria());
            Assertions.assertEquals("Doces", resultado.getNomeCategoria());
        }

        @Test
        @DisplayName("3.2.2 Deve buscar produto que está sem categoria")
        void deveBuscarProdutoSemCategoria() {
            // Given
            Integer id = 10;
            Produto semCategoria = criarProduto(id, "Taiyaki", "15.00", null);

            // When
            Mockito.when(produtoRepositorio.findById(id)).thenReturn(Optional.of(semCategoria));
            ProdutoRespostaDTO resultado = produtoService.buscarProduto(id);

            // Then
            Assertions.assertEquals("Taiyaki", resultado.getNome());
            Assertions.assertNull(resultado.getIdCategoria());
            Assertions.assertNull(resultado.getNomeCategoria());
        }

        @Test
        @DisplayName("3.2.3 Deve lançar 404 quando produto não for encontrado")
        void deveLancarNotFoundQuandoProdutoNaoEncontrado() {
            // Given
            Integer id = 99;

            // When
            Mockito.when(produtoRepositorio.findById(id)).thenReturn(Optional.empty());

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> produtoService.buscarProduto(id));

            Assertions.assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
            Assertions.assertEquals("Produto não encontrado.", exception.getReason());
        }
    }

    @Nested
    @DisplayName("3.3 Cenários método cadastrarProduto")
    class CadastrarProdutoTest {

        @Test
        @DisplayName("3.3.1 Deve cadastrar produto com sucesso")
        void deveCadastrarProdutoComSucesso() {
            // Given
            Integer idUsuario = 1;
            Categoria doces = criarCategoria(1, "Doces");
            ProdutoCadastroDTO dto = criarDto(1);
            Produto produtoSalvo = criarProduto(20, "Taiyaki de Anko", "18.90", doces);

            // When
            Mockito.when(categoriaRepositorio.findById(1)).thenReturn(Optional.of(doces));
            Mockito.when(produtoRepositorio.save(Mockito.any(Produto.class))).thenReturn(produtoSalvo);
            ProdutoRespostaDTO resultado = produtoService.cadastrarProduto(dto, idUsuario);

            // Then
            Assertions.assertEquals(20, resultado.getIdProduto());
            Assertions.assertEquals("Taiyaki de Anko", resultado.getNome());
            Assertions.assertEquals(new BigDecimal("18.90"), resultado.getPreco());
            Assertions.assertEquals(1, resultado.getIdCategoria());
            Assertions.assertEquals("Doces", resultado.getNomeCategoria());
            Mockito.verify(autorizacaoAdminService, Mockito.times(1)).validarAdministrador(idUsuario);
            Mockito.verify(produtoRepositorio, Mockito.times(1)).save(Mockito.any(Produto.class));
        }

        @Test
        @DisplayName("3.3.2 Deve lançar 404 quando categoria não existir")
        void deveLancarNotFoundQuandoCategoriaNaoExistir() {
            // Given
            Integer idUsuario = 1;
            ProdutoCadastroDTO dto = criarDto(99);

            // When
            Mockito.when(categoriaRepositorio.findById(99)).thenReturn(Optional.empty());

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> produtoService.cadastrarProduto(dto, idUsuario));

            Assertions.assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
            Assertions.assertEquals("Categoria não encontrada.", exception.getReason());
            Mockito.verify(produtoRepositorio, Mockito.never()).save(Mockito.any(Produto.class));
        }

        @Test
        @DisplayName("3.3.3 Não deve cadastrar quando usuário não for administrador")
        void deveLancarForbiddenQuandoUsuarioNaoForAdministrador() {
            // Given
            Integer idUsuario = 2;
            ProdutoCadastroDTO dto = criarDto(1);

            // When
            simularUsuarioSemPermissao(idUsuario);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> produtoService.cadastrarProduto(dto, idUsuario));

            Assertions.assertEquals(HttpStatus.FORBIDDEN, exception.getStatusCode());
            Mockito.verifyNoInteractions(produtoRepositorio);
            Mockito.verifyNoInteractions(categoriaRepositorio);
        }
    }

    @Nested
    @DisplayName("3.4 Cenários método atualizarProduto")
    class AtualizarProdutoTest {

        @Test
        @DisplayName("3.4.1 Deve atualizar produto aplicando os novos dados")
        void deveAtualizarProdutoComSucesso() {
            // Given
            Integer id = 10;
            Integer idUsuario = 1;

            Categoria salgados = criarCategoria(2, "Salgados");
            Categoria doces = criarCategoria(1, "Doces");
            Produto produto = criarProduto(id, "Nome Antigo", "10.00", salgados);
            produto.setDescricao("Descrição antiga");
            produto.setImagemUrl("https://imagem-antiga.com/foto.png");

            ProdutoCadastroDTO dto = criarDto(1);

            // When
            Mockito.when(produtoRepositorio.findById(id)).thenReturn(Optional.of(produto));
            Mockito.when(categoriaRepositorio.findById(1)).thenReturn(Optional.of(doces));
            Mockito.when(produtoRepositorio.save(produto)).thenReturn(produto);
            ProdutoRespostaDTO resultado = produtoService.atualizarProduto(id, dto, idUsuario);

            // Then
            Assertions.assertEquals("Taiyaki de Anko", resultado.getNome());
            Assertions.assertEquals(new BigDecimal("18.90"), resultado.getPreco());
            Assertions.assertNull(resultado.getDescricao());
            Assertions.assertNull(resultado.getImagemUrl());
            Assertions.assertEquals(1, resultado.getDisponivel());
            Assertions.assertEquals(1, resultado.getIdCategoria());
            Assertions.assertEquals("Doces", resultado.getNomeCategoria());
            Mockito.verify(autorizacaoAdminService, Mockito.times(1)).validarAdministrador(idUsuario);
            Mockito.verify(produtoRepositorio, Mockito.times(1)).save(produto);
        }

        @Test
        @DisplayName("3.4.2 Deve lançar 404 quando produto não for encontrado")
        void deveLancarNotFoundQuandoProdutoNaoEncontrado() {
            // Given
            Integer id = 99;
            Integer idUsuario = 1;
            ProdutoCadastroDTO dto = criarDto(1);

            // When
            Mockito.when(produtoRepositorio.findById(id)).thenReturn(Optional.empty());

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> produtoService.atualizarProduto(id, dto, idUsuario));

            Assertions.assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
            Assertions.assertEquals("Produto não encontrado.", exception.getReason());
            Mockito.verify(produtoRepositorio, Mockito.never()).save(Mockito.any(Produto.class));
        }

        @Test
        @DisplayName("3.4.3 Deve lançar 404 quando categoria informada não existir")
        void deveLancarNotFoundQuandoCategoriaNaoExistir() {
            // Given
            Integer id = 10;
            Integer idUsuario = 1;
            Produto produto = criarProduto(id, "Taiyaki", "15.00", criarCategoria(1, "Doces"));
            ProdutoCadastroDTO dto = criarDto(99);

            // When
            Mockito.when(produtoRepositorio.findById(id)).thenReturn(Optional.of(produto));
            Mockito.when(categoriaRepositorio.findById(99)).thenReturn(Optional.empty());

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> produtoService.atualizarProduto(id, dto, idUsuario));

            Assertions.assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
            Assertions.assertEquals("Categoria não encontrada.", exception.getReason());
            Mockito.verify(produtoRepositorio, Mockito.never()).save(produto);
        }

        @Test
        @DisplayName("3.4.4 Não deve atualizar quando usuário não for administrador")
        void deveLancarForbiddenQuandoUsuarioNaoForAdministrador() {
            // Given
            Integer id = 10;
            Integer idUsuario = 2;
            ProdutoCadastroDTO dto = criarDto(1);

            // When
            simularUsuarioSemPermissao(idUsuario);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> produtoService.atualizarProduto(id, dto, idUsuario));

            Assertions.assertEquals(HttpStatus.FORBIDDEN, exception.getStatusCode());
            Mockito.verifyNoInteractions(produtoRepositorio);
        }
    }

    @Nested
    @DisplayName("3.5 Cenários método excluirProduto")
    class ExcluirProdutoTest {

        @Test
        @DisplayName("3.5.1 Deve excluir produto com sucesso")
        void deveExcluirProdutoComSucesso() {
            // Given
            Integer id = 10;
            Integer idUsuario = 1;
            Produto produto = criarProduto(id, "Taiyaki", "15.00", criarCategoria(1, "Doces"));

            // When
            Mockito.when(produtoRepositorio.findById(id)).thenReturn(Optional.of(produto));

            // Then
            Assertions.assertDoesNotThrow(() -> produtoService.excluirProduto(id, idUsuario));
            Mockito.verify(autorizacaoAdminService, Mockito.times(1)).validarAdministrador(idUsuario);
            Mockito.verify(produtoRepositorio, Mockito.times(1)).delete(produto);
        }

        @Test
        @DisplayName("3.5.2 Deve lançar 404 quando produto não for encontrado")
        void deveLancarNotFoundQuandoProdutoNaoEncontrado() {
            // Given
            Integer id = 99;
            Integer idUsuario = 1;

            // When
            Mockito.when(produtoRepositorio.findById(id)).thenReturn(Optional.empty());

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> produtoService.excluirProduto(id, idUsuario));

            Assertions.assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
            Assertions.assertEquals("Produto não encontrado.", exception.getReason());
            Mockito.verify(produtoRepositorio, Mockito.never()).delete(Mockito.any(Produto.class));
        }

        @Test
        @DisplayName("3.5.3 Não deve excluir quando usuário não for administrador")
        void deveLancarForbiddenQuandoUsuarioNaoForAdministrador() {
            // Given
            Integer id = 10;
            Integer idUsuario = 2;

            // When
            simularUsuarioSemPermissao(idUsuario);

            // Then
            ResponseStatusException exception = Assertions.assertThrows(ResponseStatusException.class,
                    () -> produtoService.excluirProduto(id, idUsuario));

            Assertions.assertEquals(HttpStatus.FORBIDDEN, exception.getStatusCode());
            Mockito.verifyNoInteractions(produtoRepositorio);
        }
    }
}
