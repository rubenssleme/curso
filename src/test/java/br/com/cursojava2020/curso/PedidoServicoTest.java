package br.com.cursojava2020.curso;

import br.com.cursojava2020.curso.model.entities.Pedido;
import br.com.cursojava2020.curso.model.enums.PedidoStatus;
import br.com.cursojava2020.curso.repository.PedidoRepositorio;
import br.com.cursojava2020.curso.service.PedidoServico;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PedidoServicoTest {

    @Mock
    private PedidoRepositorio pedidoRepositorio;

    @InjectMocks
    private PedidoServico pedidoServico;

    private Pedido pedido;

    @BeforeEach
    void setUp() {
        pedido = new Pedido(1L, Instant.now(), PedidoStatus.AGUARDANDO_PAGAMENTO, null);
    }

    @Test
    void findAllShouldReturnListOfPedidos() {
        List<Pedido> pedidos = List.of(
                new Pedido(1L, Instant.now(), PedidoStatus.AGUARDANDO_PAGAMENTO, null),
                new Pedido(2L, Instant.now(), PedidoStatus.PAGO, null)
        );
        when(pedidoRepositorio.findAll()).thenReturn(pedidos);

        List<Pedido> result = pedidoServico.findAll();

        assertEquals(2, result.size());
        assertNotNull(result.get(0).getId());
        verify(pedidoRepositorio, times(1)).findAll();
    }

    @Test
    void findAllShouldReturnEmptyListWhenNoPedidosExist() {
        when(pedidoRepositorio.findAll()).thenReturn(List.of());

        List<Pedido> result = pedidoServico.findAll();

        assertTrue(result.isEmpty());
        verify(pedidoRepositorio, times(1)).findAll();
    }

    @Test
    void findByIdShouldReturnPedidoWhenIdExists() {
        when(pedidoRepositorio.findById(1L)).thenReturn(Optional.of(pedido));

        Pedido result = pedidoServico.findById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(pedidoRepositorio, times(1)).findById(1L);
    }

    @Test
    void findByIdShouldThrowExceptionWhenIdDoesNotExist() {
        when(pedidoRepositorio.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () -> pedidoServico.findById(99L));
        verify(pedidoRepositorio, times(1)).findById(99L);
    }
}
