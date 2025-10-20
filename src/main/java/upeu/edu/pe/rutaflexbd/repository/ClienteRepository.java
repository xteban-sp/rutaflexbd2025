package upeu.edu.pe.rutaflexbd.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upeu.edu.pe.rutaflexbd.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    boolean existsByRuc(String ruc);
}