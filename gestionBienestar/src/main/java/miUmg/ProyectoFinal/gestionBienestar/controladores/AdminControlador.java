package miUmg.ProyectoFinal.gestionBienestar.controladores;


import lombok.RequiredArgsConstructor;
import miUmg.ProyectoFinal.gestionBienestar.dto.cliente.ClienteDTO;
import miUmg.ProyectoFinal.gestionBienestar.dto.cliente.ClienteParcialDTO;
import miUmg.ProyectoFinal.gestionBienestar.servicios.AdminServicio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminControlador {
    private final AdminServicio servicio_Admin;
    @GetMapping
    public ResponseEntity<List<ClienteDTO>> listarTodos() {
        List<ClienteDTO> usuario = servicio_Admin.listaUsuarios();
        return new ResponseEntity<>(usuario, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteDTO> buscarPorID(@PathVariable long id) {
        ClienteDTO usuario = servicio_Admin.buscaID(id);
        return new ResponseEntity<>(usuario, HttpStatus.OK);
    }

    @PostMapping("/añadirCliente")
    public ResponseEntity<ClienteDTO> insertarUsuario(@RequestBody ClienteParcialDTO nuevoUsuario) throws Exception {
        ClienteDTO nuevoUsuarioAgregado = servicio_Admin.Guardar(nuevoUsuario);
        return new ResponseEntity<>(nuevoUsuarioAgregado, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteDTO> actualizaUsuario(@PathVariable long id, @RequestBody ClienteParcialDTO usuario) throws Exception {
        return new ResponseEntity<>(servicio_Admin.Actualizar(id, usuario), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borraUsuario(@PathVariable Integer id) {
        servicio_Admin.eliminar(id);
        return ResponseEntity.ok().build();
    }
}
