package br.com.cursojava2020.curso;

import br.com.cursojava2020.curso.mapper.UsuarioMapperImpl;
import br.com.cursojava2020.curso.model.dto.UsuarioDTO;
import br.com.cursojava2020.curso.model.entities.Usuario;
import br.com.cursojava2020.curso.model.response.UsuarioResponse;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CoverageTest {

    @Test
    public void testApplicationMain() {
        // apenas garantir que o ponto de entrada roda sem lançar exceções
        Application.main(new String[] { "--spring.main.banner-mode=off" });
    }

    @Test
    public void testUsuarioMapperAndDto() {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setId(123L);
        dto.setNome("Nome Teste");
        dto.setEmail("teste@example.com");
        dto.setTelefone("+5511999999999");

        UsuarioMapperImpl mapper = new UsuarioMapperImpl();

        Usuario usuario = mapper.usuarioDtoToUsuario(dto);
        assertNotNull(usuario);
        assertEquals(dto.getId(), usuario.getId());
        assertEquals(dto.getNome(), usuario.getNome());
        assertEquals(dto.getEmail(), usuario.getEmail());
        assertEquals(dto.getTelefone(), usuario.getTelefone());

        UsuarioResponse response = mapper.map(dto);
        assertNotNull(response);

        List<UsuarioResponse> lista = mapper.usuarioDtoToList(List.of(dto));
        assertNotNull(lista);
        assertEquals(1, lista.size());
    }
}
