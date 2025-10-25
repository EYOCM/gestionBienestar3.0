package miUmg.ProyectoFinal.gestionBienestar.controladores;

import lombok.RequiredArgsConstructor;
import miUmg.ProyectoFinal.gestionBienestar.dto.cliente.ClienteDTO;
import miUmg.ProyectoFinal.gestionBienestar.dto.cliente.ClienteParcialDTO;
import miUmg.ProyectoFinal.gestionBienestar.servicios.ClienteServicio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/me")
@RequiredArgsConstructor
public class ClienteControlador {

    private final ClienteServicio servicio_Cliente;

    @GetMapping("/info")
    public ResponseEntity<ClienteDTO> miInfo() {
        ClienteDTO clienteLogueado = servicio_Cliente.mostrarInfo();
        return new ResponseEntity<>(clienteLogueado, HttpStatus.OK);
    }

    @PutMapping()
    public ResponseEntity<ClienteDTO> actualizaMiUsuario(@RequestBody ClienteParcialDTO usuario) throws Exception {
        ClienteDTO actualizado = servicio_Cliente.Actualizar(usuario);
        return new ResponseEntity<>(actualizado, HttpStatus.OK);
    }

    @DeleteMapping("/borrar")
    public ResponseEntity<Void> borraMiUsuario() {
        servicio_Cliente.eliminar();
        return ResponseEntity.ok().build();
    }
}
