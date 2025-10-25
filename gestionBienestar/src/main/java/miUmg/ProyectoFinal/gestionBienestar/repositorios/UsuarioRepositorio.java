package miUmg.ProyectoFinal.gestionBienestar.repositorios;

import miUmg.ProyectoFinal.gestionBienestar.modelo.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository //Indicamos que esta interfaz es un bean de repositorio
public interface UsuarioRepositorio extends JpaRepository<Usuario,Long> { // usamos la interfaz JpaRepository para
    // generar los metodos mas comunes de la clase repositorio.

    boolean existsByDpi(String dpi);

    boolean existsByEmail(String email);

    Optional<Usuario> findByEmail(String email);

}