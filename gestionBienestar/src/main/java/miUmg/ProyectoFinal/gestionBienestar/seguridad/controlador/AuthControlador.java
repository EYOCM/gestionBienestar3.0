package miUmg.ProyectoFinal.gestionBienestar.seguridad.controlador;

import lombok.RequiredArgsConstructor;
import miUmg.ProyectoFinal.gestionBienestar.dto.cliente.ClienteParcialDTO;
import miUmg.ProyectoFinal.gestionBienestar.seguridad.dto.AuthResponseDTO;
import miUmg.ProyectoFinal.gestionBienestar.seguridad.dto.LoginRequestDTO;
import miUmg.ProyectoFinal.gestionBienestar.seguridad.servicio.AuthServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthControlador {

    private final AuthServicio authServicio;

    @PostMapping(value = "/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody LoginRequestDTO request) throws Exception{
        return ResponseEntity.ok(authServicio.login(request));
    }

    @PostMapping( value = "/register" )
    public ResponseEntity<AuthResponseDTO> register(@RequestBody ClienteParcialDTO request) throws Exception{
        return ResponseEntity.ok(authServicio.register(request));
    }
}
