package upeu.edu.pe.rutaflexbd.controller.general;

import upeu.edu.pe.rutaflexbd.dto.MantenimientoDTO;
import upeu.edu.pe.rutaflexbd.service.service.MantenimientoService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/mantenimientos")
@CrossOrigin(origins = "*")
public class MantenimientoController {

    private static final Logger logger = LoggerFactory.getLogger(MantenimientoController.class);

    private final MantenimientoService mantenimientoService;

    public MantenimientoController(MantenimientoService mantenimientoService) {
        this.mantenimientoService = mantenimientoService;
    }

    @GetMapping
    public ResponseEntity<List<MantenimientoDTO>> findAll() {
        try {
            logger.info("Obteniendo todos los mantenimientos");
            List<MantenimientoDTO> mantenimientos = mantenimientoService.findAll();
            return ResponseEntity.ok(mantenimientos);
        } catch (ServiceException e) {
            logger.error("Error al obtener mantenimientos: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<MantenimientoDTO> findById(@PathVariable Long id) {
        try {
            logger.info("Buscando mantenimiento con id: {}", id);
            MantenimientoDTO dto = mantenimientoService.findById(id);
            return ResponseEntity.ok(dto);
        } catch (ServiceException e) {
            logger.warn("Mantenimiento no encontrado con id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody MantenimientoDTO dto) {
        try {
            logger.info("Creando nuevo mantenimiento");

            if (dto.getIdVehiculo() == null) {
                return ResponseEntity.badRequest().body("El ID del vehículo es obligatorio");
            }
            if (dto.getFecha() == null) {
                return ResponseEntity.badRequest().body("La fecha es obligatoria");
            }

            MantenimientoDTO created = mantenimientoService.create(dto);
            logger.info("Mantenimiento creado exitosamente con id: {}", created.getIdMantenimiento());
            return new ResponseEntity<>(created, HttpStatus.CREATED);

        } catch (ServiceException e) {
            logger.error("Error al crear mantenimiento: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Error inesperado al crear mantenimiento: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno del servidor");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody MantenimientoDTO dto) {
        try {
            logger.info("Actualizando mantenimiento con id: {}", id);

            if (dto.getFecha() == null) {
                return ResponseEntity.badRequest().body("La fecha es obligatoria");
            }

            MantenimientoDTO updated = mantenimientoService.update(id, dto);
            return ResponseEntity.ok(updated);

        } catch (ServiceException e) {
            logger.warn("Error al actualizar mantenimiento con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            logger.info("Eliminando mantenimiento con id: {}", id);
            mantenimientoService.deleteById(id);
            logger.info("Mantenimiento eliminado exitosamente");
            return ResponseEntity.noContent().build();

        } catch (ServiceException e) {
            logger.warn("Error al eliminar mantenimiento con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}