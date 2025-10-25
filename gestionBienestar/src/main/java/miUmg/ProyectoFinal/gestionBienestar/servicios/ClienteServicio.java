package miUmg.ProyectoFinal.gestionBienestar.servicios;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import miUmg.ProyectoFinal.gestionBienestar.dto.cliente.ClienteDTO;
import miUmg.ProyectoFinal.gestionBienestar.dto.cliente.ClienteParcialDTO;
import miUmg.ProyectoFinal.gestionBienestar.mappers.UsuarioMapper;
import miUmg.ProyectoFinal.gestionBienestar.modelo.Usuario;
import miUmg.ProyectoFinal.gestionBienestar.repositorios.UsuarioRepositorio;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ClienteServicio {

    private final UsuarioRepositorio repo_Usuarios;

    public ClienteDTO mostrarInfo() {
        Long id = getUsuarioLogueado();
        Usuario usuarioEncontrado = repo_Usuarios.findById(id).orElseThrow(() -> new EntityNotFoundException("Usuario con el ID" + " '" + id + "' " + "no existe."));
        return UsuarioMapper.Mapper.toUsuarioDTO(usuarioEncontrado);
    }


    public ClienteDTO Actualizar(ClienteParcialDTO actualiza) throws Exception {
        Long id = getUsuarioLogueado();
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
            usuarioExiste.setPassword(actualiza.getPassword());
        }

        Usuario usuarioGuardado = repo_Usuarios.save(usuarioExiste);

        return UsuarioMapper.Mapper.toUsuarioDTO(usuarioGuardado);
    }

    public void eliminar() {
        Long id = getUsuarioLogueado();
        if (repo_Usuarios.existsById(id)) {
            repo_Usuarios.deleteById(id);
            SecurityContextHolder.clearContext();
        } else {
            throw new EntityNotFoundException("Su usuario ya no existe");
        }
    }

    private Long getUsuarioLogueado() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuarioLogueado = (Usuario) auth.getPrincipal();
        return usuarioLogueado.getId();
    }

}