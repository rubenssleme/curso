package br.com.cursojava2020.curso;

import br.com.cursojava2020.curso.model.entities.Usuario;
import br.com.cursojava2020.curso.repository.UsuarioRepositorio;
import br.com.cursojava2020.curso.service.UsuarioServico;
import br.com.cursojava2020.curso.service.exceptions.DatabaseException;
import br.com.cursojava2020.curso.service.exceptions.ResourceNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UsuarioServicoTest {

    @Mock
    private UsuarioRepositorio usuarioRepositorio;

    @InjectMocks
    private UsuarioServico usuarioServico;

    private Usuario usuario;

    @BeforeEach
    void setUp() {
        usuario = new Usuario(1L, "João Silva", "joao@example.com", "11999999999", "senha123");
    }

    @Test
    void findAllShouldReturnListOfUsuarios() {
        List<Usuario> usuarios = List.of(
                new Usuario(1L, "João", "joao@example.com", "11999999999", "senha1"),
                new Usuario(2L, "Maria", "maria@example.com", "11888888888", "senha2")
        );
        when(usuarioRepositorio.findAll()).thenReturn(usuarios);

        List<Usuario> result = usuarioServico.findAll();

        assertEquals(2, result.size());
        assertEquals("João", result.get(0).getNome());
        verify(usuarioRepositorio, times(1)).findAll();
    }

    @Test
    void findAllShouldReturnEmptyListWhenNoUsuariosExist() {
        when(usuarioRepositorio.findAll()).thenReturn(List.of());

        List<Usuario> result = usuarioServico.findAll();

        assertTrue(result.isEmpty());
        verify(usuarioRepositorio, times(1)).findAll();
    }

    @Test
    void findByIdShouldReturnUsuarioWhenIdExists() {
        when(usuarioRepositorio.findById(1L)).thenReturn(Optional.of(usuario));

        Usuario result = usuarioServico.findById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("João Silva", result.getNome());
        verify(usuarioRepositorio, times(1)).findById(1L);
    }

    @Test
    void findByIdShouldThrowResourceNotFoundExceptionWhenIdDoesNotExist() {
        when(usuarioRepositorio.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> usuarioServico.findById(99L));
        verify(usuarioRepositorio, times(1)).findById(99L);
    }

    @Test
    void insertShouldSaveAndReturnUsuario() {
        Usuario novoUsuario = new Usuario(null, "Pedro", "pedro@example.com", "11777777777", "senha3");
        Usuario savedUsuario = new Usuario(3L, "Pedro", "pedro@example.com", "11777777777", "senha3");
        when(usuarioRepositorio.save(novoUsuario)).thenReturn(savedUsuario);

        Usuario result = usuarioServico.insert(novoUsuario);

        assertNotNull(result);
        assertEquals(3L, result.getId());
        assertEquals("Pedro", result.getNome());
        verify(usuarioRepositorio, times(1)).save(novoUsuario);
    }

    @Test
    void deleteShouldRemoveUsuarioWhenIdExists() {
        doNothing().when(usuarioRepositorio).deleteById(1L);

        usuarioServico.delete(1L);

        verify(usuarioRepositorio, times(1)).deleteById(1L);
    }

    @Test
    void deleteShouldThrowResourceNotFoundExceptionWhenIdDoesNotExist() {
        doThrow(EmptyResultDataAccessException.class).when(usuarioRepositorio).deleteById(99L);

        assertThrows(ResourceNotFoundException.class, () -> usuarioServico.delete(99L));
        verify(usuarioRepositorio, times(1)).deleteById(99L);
    }

    @Test
    void deleteShouldThrowDatabaseExceptionWhenDataIntegrityViolation() {
        doThrow(DataIntegrityViolationException.class).when(usuarioRepositorio).deleteById(1L);

        assertThrows(DatabaseException.class, () -> usuarioServico.delete(1L));
        verify(usuarioRepositorio, times(1)).deleteById(1L);
    }

    @Test
    void updateShouldModifyUsuarioWhenIdExists() {
        Usuario usuarioAtualizado = new Usuario(1L, "João Silva Updated", "joao.updated@example.com", "11988888888", "senha123");
        when(usuarioRepositorio.getOne(1L)).thenReturn(usuario);
        when(usuarioRepositorio.save(usuario)).thenReturn(usuarioAtualizado);

        Usuario result = usuarioServico.update(1L, usuarioAtualizado);

        assertNotNull(result);
        assertEquals("João Silva Updated", result.getNome());
        assertEquals("joao.updated@example.com", result.getEmail());
        verify(usuarioRepositorio, times(1)).getOne(1L);
        verify(usuarioRepositorio, times(1)).save(usuario);
    }

    @Test
    void updateShouldThrowResourceNotFoundExceptionWhenIdDoesNotExist() {
        when(usuarioRepositorio.getOne(99L)).thenThrow(jakarta.persistence.EntityNotFoundException.class);

        assertThrows(ResourceNotFoundException.class, () -> usuarioServico.update(99L, usuario));
        verify(usuarioRepositorio, times(1)).getOne(99L);
    }
}
