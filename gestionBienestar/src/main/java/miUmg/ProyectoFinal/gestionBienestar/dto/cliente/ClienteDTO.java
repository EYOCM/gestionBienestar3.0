package miUmg.ProyectoFinal.gestionBienestar.dto.cliente;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClienteDTO {
    private long id;
    private String nombreCompleto;
    private String dpi;
    private LocalDate fechaNacimiento;
    private String telefono;
    private String email;
}
