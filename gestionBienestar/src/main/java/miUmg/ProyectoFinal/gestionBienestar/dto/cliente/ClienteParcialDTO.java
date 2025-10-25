package miUmg.ProyectoFinal.gestionBienestar.dto.cliente;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClienteParcialDTO {
    private String nombreCompleto;
    private String dpi;
    private LocalDate fechaNacimiento;
    private String telefono;
    private String email;
    private String password;
}
