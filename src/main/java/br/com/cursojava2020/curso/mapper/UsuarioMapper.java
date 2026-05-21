package br.com.cursojava2020.curso.mapper;

import br.com.cursojava2020.curso.model.dto.UsuarioDTO;
import br.com.cursojava2020.curso.model.entities.Usuario;
import br.com.cursojava2020.curso.model.response.UsuarioResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {
    UsuarioResponse map(UsuarioDTO value);

    @Mapping(target = "senha", ignore = true)
    @Mapping(target = "pedidos", ignore = true)
    Usuario usuarioDtoToUsuario(UsuarioDTO usuarioDTO);

    List<UsuarioResponse> usuarioDtoToList(List<UsuarioDTO> usuario);
}
