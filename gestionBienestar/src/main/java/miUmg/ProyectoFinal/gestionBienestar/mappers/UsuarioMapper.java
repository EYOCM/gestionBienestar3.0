package miUmg.ProyectoFinal.gestionBienestar.mappers;

import miUmg.ProyectoFinal.gestionBienestar.dto.cliente.ClienteDTO;
import miUmg.ProyectoFinal.gestionBienestar.dto.cliente.ClienteParcialDTO;
import miUmg.ProyectoFinal.gestionBienestar.modelo.Cliente;
import miUmg.ProyectoFinal.gestionBienestar.modelo.Usuario;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.zip.DataFormatException;

@Mapper
public interface UsuarioMapper {

    UsuarioMapper Mapper = Mappers.getMapper(UsuarioMapper.class);

    @Mapping(target = "id", ignore = true)
    Cliente toClienteNuevo(ClienteParcialDTO clienteNuevo) throws DataFormatException;

    ClienteDTO toUsuarioDTO(Usuario usuario);

    List<ClienteDTO> toUsuarioDTOList(List<Usuario> listaClientes);


}