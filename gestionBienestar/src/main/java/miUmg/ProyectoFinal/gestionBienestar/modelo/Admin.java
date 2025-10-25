package miUmg.ProyectoFinal.gestionBienestar.modelo;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import miUmg.ProyectoFinal.gestionBienestar.utilidades.Role;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

@Entity
@DiscriminatorValue("ADMIN")

public class Admin extends Usuario{
    Role role = Role.ADMIN;

    public Admin(String nombreCompleto, String dpi, LocalDate fechaNacimiento, String telefono, String email, String password) {
        super(nombreCompleto, dpi, fechaNacimiento, telefono, email, password); // pasamos los valores del constructor al constructor de la clase abstracta
    }

    public Admin(Long id,String nombreCompleto, String dpi, LocalDate fechaNacimiento, String telefono, String email, String password) {
        super(id,nombreCompleto, dpi, fechaNacimiento, telefono, email, password); // pasamos los valores del constructor al constructor de la clase abstracta
    }

    public Admin(){
        super();
    }

    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + role.name()));
    }
}
