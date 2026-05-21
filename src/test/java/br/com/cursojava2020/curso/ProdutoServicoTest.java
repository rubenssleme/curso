package br.com.cursojava2020.curso;

import br.com.cursojava2020.curso.model.entities.Produto;
import br.com.cursojava2020.curso.repository.ProdutoRepositorio;
import br.com.cursojava2020.curso.service.ProdutoServico;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProdutoServicoTest {

    @Mock
    private ProdutoRepositorio produtoRepositorio;

    @InjectMocks
    private ProdutoServico produtoServico;

    private Produto produto;

    @BeforeEach
    void setUp() {
        produto = new Produto(1L, "Notebook", 2000.0, null);
    }

    @Test
    void findAllShouldReturnListOfProdutos() {
        List<Produto> produtos = List.of(
                new Produto(1L, "Notebook", 2000.0, null),
                new Produto(2L, "Mouse", 50.0, null)
        );
        when(produtoRepositorio.findAll()).thenReturn(produtos);

        List<Produto> result = produtoServico.findAll();

        assertEquals(2, result.size());
        assertEquals("Notebook", result.get(0).getNome());
        verify(produtoRepositorio, times(1)).findAll();
    }

    @Test
    void findAllShouldReturnEmptyListWhenNoProdutosExist() {
        when(produtoRepositorio.findAll()).thenReturn(List.of());

        List<Produto> result = produtoServico.findAll();

        assertTrue(result.isEmpty());
        verify(produtoRepositorio, times(1)).findAll();
    }

    @Test
    void findByIdShouldReturnProdutoWhenIdExists() {
        when(produtoRepositorio.findById(1L)).thenReturn(Optional.of(produto));

        Produto result = produtoServico.findById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Notebook", result.getNome());
        verify(produtoRepositorio, times(1)).findById(1L);
    }

    @Test
    void findByIdShouldThrowExceptionWhenIdDoesNotExist() {
        when(produtoRepositorio.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () -> produtoServico.findById(99L));
        verify(produtoRepositorio, times(1)).findById(99L);
    }

    @Test
    void insertShouldSaveAndReturnProduto() {
        Produto novoProduto = new Produto(null, "Teclado", 150.0, null);
        Produto savedProduto = new Produto(3L, "Teclado", 150.0, null);
        when(produtoRepositorio.save(novoProduto)).thenReturn(savedProduto);

        Produto result = produtoServico.insert(novoProduto);

        assertNotNull(result);
        assertEquals(3L, result.getId());
        assertEquals("Teclado", result.getNome());
        verify(produtoRepositorio, times(1)).save(novoProduto);
    }
}
