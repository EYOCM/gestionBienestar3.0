package miUmg.ProyectoFinal.gestionBienestar.seguridad.servicio;

import lombok.RequiredArgsConstructor;
import miUmg.ProyectoFinal.gestionBienestar.dto.cliente.ClienteParcialDTO;
import miUmg.ProyectoFinal.gestionBienestar.mappers.UsuarioMapper;
import miUmg.ProyectoFinal.gestionBienestar.modelo.Usuario;
import miUmg.ProyectoFinal.gestionBienestar.repositorios.UsuarioRepositorio;
import miUmg.ProyectoFinal.gestionBienestar.seguridad.dto.AuthResponseDTO;
import miUmg.ProyectoFinal.gestionBienestar.seguridad.dto.LoginRequestDTO;
import miUmg.ProyectoFinal.gestionBienestar.seguridad.jwt.JwtService;
import miUmg.ProyectoFinal.gestionBienestar.utilidades.ValidadorDTO;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServicio {

    private final UsuarioRepositorio repo_Usuario;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final ValidadorDTO validadorDTO;
    private final PasswordEncoder passwordEncoder;

    public AuthResponseDTO login(LoginRequestDTO request) throws Exception {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        UserDetails usuario = repo_Usuario.findByEmail(request.getEmail()).orElseThrow();

        String token = jwtService.getToken(usuario);
        return AuthResponseDTO.builder()
                .token(token)
                .build();
    }

    public AuthResponseDTO register(ClienteParcialDTO request) throws Exception {

        validadorDTO.validarClienteNuevo(request);
        Usuario usuarioNuevo = UsuarioMapper.Mapper.toClienteNuevo(request);
        usuarioNuevo.setPassword(passwordEncoder.encode(usuarioNuevo.getPassword()));
        Usuario usuarioCreado = repo_Usuario.save(usuarioNuevo);
        return AuthResponseDTO.builder()
                .token(jwtService.getToken(usuarioCreado))
                .build();

    }

}

