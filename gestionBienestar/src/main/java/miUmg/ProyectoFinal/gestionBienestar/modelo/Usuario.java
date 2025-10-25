package miUmg.ProyectoFinal.gestionBienestar.modelo;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDate;
import java.util.zip.DataFormatException;

@Entity // Indica a Spring que este es un bean de tipo Entity/Modelo
@Inheritance(strategy = InheritanceType.SINGLE_TABLE) //
@Table(name = "clientes") // mapea la tabla con la clase modelo
@Data // Agrega automaticamente Setters y getters
@DiscriminatorColumn(name = "tipo_usuario", discriminatorType = DiscriminatorType.STRING)
// Columna para distinguir que tipo
//de clase se va a crear
public abstract class Usuario implements UserDetails {

    @Id //Define la clave primaria.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(nullable = false)
    private String nombreCompleto;
    @Column(unique = true, nullable = false) // Se le indica que debe ser unico,
    // con valor distinto a nulo y de 13 digitos
    private String dpi;
    @Column(nullable = false)
    private LocalDate fechaNacimiento;
    @Column(nullable = false)
    private String telefono;
    @Column(unique = true, nullable = false)
    private String email;
    @Column(nullable = false)
    private String password;

    public Usuario(String nombreCompleto, String dpi, LocalDate fechaNacimiento, String telefono, String email, String password) {
        this.nombreCompleto = nombreCompleto;
        this.dpi = dpi;
        this.fechaNacimiento = fechaNacimiento;
        this.telefono = telefono;
        this.email = email;
        this.password = password;
    }

    public Usuario(Long id, String nombreCompleto, String dpi, LocalDate fechaNacimiento, String telefono, String email, String password) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.dpi = dpi;
        this.fechaNacimiento = fechaNacimiento;
        this.telefono = telefono;
        this.email = email;
        this.password = password;
    }

    public Usuario() {
    }

    public void setDpi(String dpi) throws DataFormatException {
        final String propiedad = "DPI";
        esTextoVacio(dpi, propiedad);
        esTextoSoloNumeros(dpi, propiedad);
        tieneLongitudCorrecta(dpi, 8, 13, propiedad);

        this.dpi = dpi;
    }

    public void setNombreCompleto(String nombreCompleto) throws DataFormatException {
        final String propiedad = "Nombre Completo";
        esTextoVacio(nombreCompleto, propiedad);
        esTextoSololetras(nombreCompleto, propiedad);

        this.nombreCompleto = nombreCompleto;
    }

    public void setTelefono(String telefono) throws DataFormatException {
        final String propiedad = "telefono";
        esTextoVacio(telefono, propiedad);
        esTextoSoloNumeros(telefono, propiedad);
        tieneLongitudCorrecta(telefono, 8, 13, propiedad);

        this.telefono = telefono;
    }

    public void setEmail(String email) throws DataFormatException {
        final String propiedad = "email";
        esTextoVacio(email, propiedad);
        boolean tieneFormatoEmail = email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
        if (!tieneFormatoEmail) {
            throw new DataFormatException("El campo email no tiene un formato valido. ");
        }

        this.email = email;
    }

    public void setPassword(String password) throws DataFormatException {

        this.password = password; // Se va a encriptar en la capa de seguridad
    }


    private void esTextoVacio(String texto, String propiedad) throws DataFormatException {
        boolean estaVacio = texto.isBlank();
        if (estaVacio) {
            throw new DataFormatException("El campo " + propiedad + " no puedes estar vacio");
        }
    }

    private void esTextoSoloNumeros(String texto, String propiedad) throws DataFormatException {
        boolean tieneLetras = texto.matches(".*[^0-9].*");
        if (tieneLetras) {
            throw new DataFormatException("El campo " + propiedad + " solo puede tener numeros. ");
        }
    }

    private void esTextoSololetras(String texto, String propiedad) throws DataFormatException {
        boolean tieneNumeros = texto.matches(".*\\d.*");
        if (tieneNumeros) {
            throw new DataFormatException("El campo " + propiedad + " solo puede tener letras. ");
        }
    }

    private void tieneLongitudCorrecta(String texto, int min, int max, String propiedad) throws DataFormatException {
        boolean tieneFormatoCorrecto = texto.length() >= min && texto.length() <= max;
        if (!tieneFormatoCorrecto) {
            throw new DataFormatException("El campo " + propiedad + " debe tener minimo " + min + " y maximo " + max + " digitos.");
        }

    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }


}

