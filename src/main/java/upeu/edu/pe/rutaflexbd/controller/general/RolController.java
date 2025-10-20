package upeu.edu.pe.rutaflexbd.controller.general;

import upeu.edu.pe.rutaflexbd.dto.RolDTO;
import upeu.edu.pe.rutaflexbd.service.service.RolService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/v1/roles")
@CrossOrigin(origins = "*")
public class RolController {

    private static final Logger logger = LoggerFactory.getLogger(RolController.class);

    private final RolService rolService;

    public RolController(RolService rolService) {
        this.rolService = rolService;
    }

    @GetMapping
    public ResponseEntity<List<RolDTO>> findAll() {
        try {
            logger.info("Obteniendo todos los roles");
            List<RolDTO> roles = rolService.findAll();
            return ResponseEntity.ok(roles);
        } catch (ServiceException e) {
            logger.error("Error al obtener roles: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<RolDTO> findById(@PathVariable Long id) {
        try {
            logger.info("Buscando rol con id: {}", id);
            RolDTO dto = rolService.findById(id);
            return ResponseEntity.ok(dto);
        } catch (ServiceException e) {
            logger.warn("Rol no encontrado con id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody RolDTO dto) {
        try {
            logger.info("Creando nuevo rol");

            if (dto.getDescripcion() == null || dto.getDescripcion().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("La descripción es obligatoria");
            }

            RolDTO created = rolService.create(dto);
            logger.info("Rol creado exitosamente con id: {}", created.getIdRol());
            return new ResponseEntity<>(created, HttpStatus.CREATED);

        } catch (ServiceException e) {
            logger.error("Error al crear rol: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Error inesperado al crear rol: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno del servidor");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody RolDTO dto) {
        try {
            logger.info("Actualizando rol con id: {}", id);

            if (dto.getDescripcion() == null || dto.getDescripcion().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("La descripción es obligatoria");
            }

            RolDTO updated = rolService.update(id, dto);
            return ResponseEntity.ok(updated);

        } catch (ServiceException e) {
            logger.warn("Error al actualizar rol con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            logger.info("Eliminando rol con id: {}", id);
            rolService.deleteById(id);
            logger.info("Rol eliminado exitosamente");
            return ResponseEntity.noContent().build();

        } catch (ServiceException e) {
            logger.warn("Error al eliminar rol con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}