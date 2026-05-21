package br.com.cursojava2020.curso;

import br.com.cursojava2020.curso.model.entities.Categoria;
import br.com.cursojava2020.curso.repository.CategoriaRepositorio;
import br.com.cursojava2020.curso.service.CategoriaServico;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CategoriaServicoTest {

    @Mock
    private CategoriaRepositorio categoriaRepositorio;

    @InjectMocks
    private CategoriaServico categoriaServico;

    private Categoria categoria;

    @BeforeEach
    void setUp() {
        categoria = new Categoria(1L, "Eletrônicos");
    }

    @Test
    void findAllShouldReturnListOfCategorias() {
        List<Categoria> categorias = List.of(
                new Categoria(1L, "Eletrônicos"),
                new Categoria(2L, "Livros")
        );
        when(categoriaRepositorio.findAll()).thenReturn(categorias);

        List<Categoria> result = categoriaServico.findAll();

        assertEquals(2, result.size());
        assertEquals("Eletrônicos", result.get(0).getNome());
        verify(categoriaRepositorio, times(1)).findAll();
    }

    @Test
    void findAllShouldReturnEmptyListWhenNoCategoriasExist() {
        when(categoriaRepositorio.findAll()).thenReturn(List.of());

        List<Categoria> result = categoriaServico.findAll();

        assertTrue(result.isEmpty());
        verify(categoriaRepositorio, times(1)).findAll();
    }

    @Test
    void findByIdShouldReturnCategoriaWhenIdExists() {
        when(categoriaRepositorio.findById(1L)).thenReturn(Optional.of(categoria));

        Categoria result = categoriaServico.findById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Eletrônicos", result.getNome());
        verify(categoriaRepositorio, times(1)).findById(1L);
    }

    @Test
    void findByIdShouldThrowExceptionWhenIdDoesNotExist() {
        when(categoriaRepositorio.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () -> categoriaServico.findById(99L));
        verify(categoriaRepositorio, times(1)).findById(99L);
    }

    @Test
    void insertShouldSaveAndReturnCategoria() {
        Categoria novaCategoria = new Categoria(null, "Roupas");
        Categoria savedCategoria = new Categoria(3L, "Roupas");
        when(categoriaRepositorio.save(novaCategoria)).thenReturn(savedCategoria);

        Categoria result = categoriaServico.insert(novaCategoria);

        assertNotNull(result);
        assertEquals(3L, result.getId());
        assertEquals("Roupas", result.getNome());
        verify(categoriaRepositorio, times(1)).save(novaCategoria);
    }
}
