package upeu.edu.pe.rutaflexbd.controller.general;

import upeu.edu.pe.rutaflexbd.dto.RolPrivilegioDTO;
import upeu.edu.pe.rutaflexbd.service.service.RolPrivilegioService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/v1/rol-privilegios")
@CrossOrigin(origins = "*")
public class RolPrivilegioController {

    private static final Logger logger = LoggerFactory.getLogger(RolPrivilegioController.class);

    private final RolPrivilegioService rolPrivilegioService;

    public RolPrivilegioController(RolPrivilegioService rolPrivilegioService) {
        this.rolPrivilegioService = rolPrivilegioService;
    }

    @GetMapping
    public ResponseEntity<List<RolPrivilegioDTO>> findAll() {
        try {
            logger.info("Obteniendo todas las asignaciones de rol-privilegio");
            List<RolPrivilegioDTO> asignaciones = rolPrivilegioService.findAll();
            return ResponseEntity.ok(asignaciones);
        } catch (ServiceException e) {
            logger.error("Error al obtener asignaciones: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<RolPrivilegioDTO> findById(@PathVariable Long id) {
        try {
            logger.info("Buscando asignación con id: {}", id);
            RolPrivilegioDTO dto = rolPrivilegioService.findById(id);
            return ResponseEntity.ok(dto);
        } catch (ServiceException e) {
            logger.warn("Asignación no encontrada con id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody RolPrivilegioDTO dto) {
        try {
            logger.info("Creando nueva asignación rol-privilegio");

            if (dto.getIdRol() == null) {
                return ResponseEntity.badRequest().body("El ID de rol es obligatorio");
            }
            if (dto.getIdPrivilegio() == null) {
                return ResponseEntity.badRequest().body("El ID de privilegio es obligatorio");
            }

            RolPrivilegioDTO created = rolPrivilegioService.create(dto);
            logger.info("Asignación creada exitosamente con id: {}", created.getIdRolPrivilegio());
            return new ResponseEntity<>(created, HttpStatus.CREATED);

        } catch (ServiceException e) {
            logger.error("Error al crear asignación: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Error inesperado al crear asignación: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno del servidor");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody RolPrivilegioDTO dto) {
        try {
            logger.info("Actualizando asignación con id: {}", id);

            if (dto.getIdRol() == null) {
                return ResponseEntity.badRequest().body("El ID de rol es obligatorio");
            }
            if (dto.getIdPrivilegio() == null) {
                return ResponseEntity.badRequest().body("El ID de privilegio es obligatorio");
            }

            RolPrivilegioDTO updated = rolPrivilegioService.update(id, dto);
            return ResponseEntity.ok(updated);

        } catch (ServiceException e) {
            logger.warn("Error al actualizar asignación con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            logger.info("Eliminando asignación con id: {}", id);
            rolPrivilegioService.deleteById(id);
            logger.info("Asignación eliminada exitosamente");
            return ResponseEntity.noContent().build();

        } catch (ServiceException e) {
            logger.warn("Error al eliminar asignación con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}