package miUmg.ProyectoFinal.gestionBienestar.utilidades;

import lombok.RequiredArgsConstructor;
import miUmg.ProyectoFinal.gestionBienestar.dto.cliente.ClienteParcialDTO;
import miUmg.ProyectoFinal.gestionBienestar.repositorios.UsuarioRepositorio;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ValidadorDTO {

    private final UsuarioRepositorio repo_Usuarios;

    public void validarClienteNuevo(ClienteParcialDTO usuarioDTO){

        boolean isNombreCompletoNull = usuarioDTO.getNombreCompleto() == null;
        boolean isDpiNull = usuarioDTO.getDpi() == null;
        boolean isFechaNacimientoNull = usuarioDTO.getFechaNacimiento() == null;
        boolean isTelefonoNull = usuarioDTO.getTelefono() == null;
        boolean isEmailNull = usuarioDTO.getEmail() == null;
        boolean isPasswordNull = usuarioDTO.getPassword() == null;

        if (isNombreCompletoNull && isDpiNull && isFechaNacimientoNull && isTelefonoNull && isEmailNull && isPasswordNull) {
            throw new IllegalArgumentException("Se necesita TODA la informacion para crear un nuevo cliente.");
        }

        if (repo_Usuarios.existsByDpi(usuarioDTO.getDpi())) {
            throw new IllegalArgumentException("El DPI ya existe en la base de datos.");
        }

        if (repo_Usuarios.existsByEmail(usuarioDTO.getEmail())) {
            throw new IllegalArgumentException("El Email ya existe en la base de datos, por favor ingrese otro email.");
        }
    }

    public void validarClienteActualizar(ClienteParcialDTO actualiza){

    }
}
