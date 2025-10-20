package upeu.edu.pe.rutaflexbd.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upeu.edu.pe.rutaflexbd.entity.Mantenimiento;

public interface MantenimientoRepository extends JpaRepository<Mantenimiento, Long> {
}