package miUmg.ProyectoFinal.gestionBienestar.servicios;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import miUmg.ProyectoFinal.gestionBienestar.dto.cliente.ClienteDTO;
import miUmg.ProyectoFinal.gestionBienestar.dto.cliente.ClienteParcialDTO;
import miUmg.ProyectoFinal.gestionBienestar.mappers.UsuarioMapper;
import miUmg.ProyectoFinal.gestionBienestar.modelo.Usuario;
import miUmg.ProyectoFinal.gestionBienestar.repositorios.UsuarioRepositorio;
import miUmg.ProyectoFinal.gestionBienestar.utilidades.ValidadorDTO;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.zip.DataFormatException;

@Service
@RequiredArgsConstructor
public class AdminServicio {

    private final UsuarioRepositorio repo_Usuarios;
    private final ValidadorDTO validadorDTO;
    private final PasswordEncoder passwordEncoder;

    public List<ClienteDTO> listaUsuarios() {
        return UsuarioMapper.Mapper.toUsuarioDTOList(repo_Usuarios.findAll());
    }

    public ClienteDTO buscaID(long id) {
        Usuario usuarioEncontrado = repo_Usuarios.findById(id).orElseThrow(() -> new EntityNotFoundException("Usuario con el ID" + " '" + id + "' " + "no existe."));
        return UsuarioMapper.Mapper.toUsuarioDTO(usuarioEncontrado);
    }


    public ClienteDTO Actualizar(Long id, ClienteParcialDTO actualiza) throws Exception {
        Usuario usuarioExiste = repo_Usuarios.findById(id).orElseThrow(() -> new EntityNotFoundException("Usuario con el ID" + " '" + id + "' " + "no existe."));
        boolean isNombreCompletoNull = actualiza.getNombreCompleto() == null;
        boolean isDpiNull = actualiza.getDpi() == null;
        boolean isFechaNacimientoNull = actualiza.getFechaNacimiento() == null;
        boolean isTelefonoNull = actualiza.getTelefono() == null;
        boolean isEmailNull = actualiza.getEmail() == null;
        boolean isPasswordNull = actualiza.getPassword() == null;

        if (isNombreCompletoNull && isDpiNull && isFechaNacimientoNull && isTelefonoNull && isEmailNull && isPasswordNull) {
            throw new IllegalArgumentException("Ingrese un valor valido para actualizar.");
        }

        if (!isDpiNull) {
            if (repo_Usuarios.existsByDpi(actualiza.getDpi())) {
                throw new IllegalArgumentException("El DPI ya existe en la base de datos.");
            }
            usuarioExiste.setDpi(actualiza.getDpi());
        }
        if (!isFechaNacimientoNull) {
            usuarioExiste.setFechaNacimiento(actualiza.getFechaNacimiento());
        }
        if (!isTelefonoNull) {
            usuarioExiste.setTelefono(actualiza.getTelefono());
        }
        if (!isEmailNull) {
            if (repo_Usuarios.existsByEmail(actualiza.getEmail())) {
                throw new IllegalArgumentException("El Email ya existe en la base de datos, por favor ingrese otro email.");
            }
            usuarioExiste.setEmail(actualiza.getEmail());
        }
        if (!isPasswordNull) {
            usuarioExiste.setPassword(passwordEncoder.encode(actualiza.getPassword()));
        }

        return UsuarioMapper.Mapper.toUsuarioDTO(repo_Usuarios.save(usuarioExiste));
    }

    public ClienteDTO Guardar(ClienteParcialDTO usuarioDTO) throws DataFormatException {
        validadorDTO.validarClienteNuevo(usuarioDTO);
        Usuario usuario = UsuarioMapper.Mapper.toClienteNuevo(usuarioDTO);
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        return UsuarioMapper.Mapper.toUsuarioDTO(repo_Usuarios.save(usuario)); //<-- este metodo crea un nuevo valor en la base
        // de datos, pero si ya existe solo lo actualiza
    }

    public void eliminar(long id) {
        if (repo_Usuarios.existsById(id)) {
            repo_Usuarios.deleteById(id);
        } else {
            throw new EntityNotFoundException("No existe ningun autor con ese ID");
        }

    }
}
