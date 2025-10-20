package upeu.edu.pe.rutaflexbd.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upeu.edu.pe.rutaflexbd.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    boolean existsByUsuario(String usuario);
    boolean existsByEmail(String email);
}