package upeu.edu.pe.rutaflexbd.controller.general;

import upeu.edu.pe.rutaflexbd.dto.PrivilegioDTO;
import upeu.edu.pe.rutaflexbd.service.service.PrivilegioService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/v1/privilegios")
@CrossOrigin(origins = "*")
public class PrivilegioController {

    private static final Logger logger = LoggerFactory.getLogger(PrivilegioController.class);

    private final PrivilegioService privilegioService;

    public PrivilegioController(PrivilegioService privilegioService) {
        this.privilegioService = privilegioService;
    }

    @GetMapping
    public ResponseEntity<List<PrivilegioDTO>> findAll() {
        try {
            logger.info("Obteniendo todos los privilegios");
            List<PrivilegioDTO> privilegios = privilegioService.findAll();
            return ResponseEntity.ok(privilegios);
        } catch (ServiceException e) {
            logger.error("Error al obtener privilegios: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<PrivilegioDTO> findById(@PathVariable Long id) {
        try {
            logger.info("Buscando privilegio con id: {}", id);
            PrivilegioDTO dto = privilegioService.findById(id);
            return ResponseEntity.ok(dto);
        } catch (ServiceException e) {
            logger.warn("Privilegio no encontrado con id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody PrivilegioDTO dto) {
        try {
            logger.info("Creando nuevo privilegio");

            if (dto.getDescripcion() == null || dto.getDescripcion().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("La descripción es obligatoria");
            }

            PrivilegioDTO created = privilegioService.create(dto);
            logger.info("Privilegio creado exitosamente con id: {}", created.getIdPrivilegio());
            return new ResponseEntity<>(created, HttpStatus.CREATED);

        } catch (ServiceException e) {
            logger.error("Error al crear privilegio: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Error inesperado al crear privilegio: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno del servidor");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody PrivilegioDTO dto) {
        try {
            logger.info("Actualizando privilegio con id: {}", id);

            if (dto.getDescripcion() == null || dto.getDescripcion().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("La descripción es obligatoria");
            }

            PrivilegioDTO updated = privilegioService.update(id, dto);
            return ResponseEntity.ok(updated);

        } catch (ServiceException e) {
            logger.warn("Error al actualizar privilegio con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            logger.info("Eliminando privilegio con id: {}", id);
            privilegioService.deleteById(id);
            logger.info("Privilegio eliminado exitosamente");
            return ResponseEntity.noContent().build();

        } catch (ServiceException e) {
            logger.warn("Error al eliminar privilegio con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}