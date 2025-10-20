package upeu.edu.pe.rutaflexbd.controller.general;

import upeu.edu.pe.rutaflexbd.dto.TipoMantenimientoDTO;
import upeu.edu.pe.rutaflexbd.service.service.TipoMantenimientoService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tipos-mantenimiento")
@CrossOrigin(origins = "*")
public class TipoMantenimientoController {

    private static final Logger logger = LoggerFactory.getLogger(TipoMantenimientoController.class);

    private final TipoMantenimientoService tipoMantenimientoService;

    public TipoMantenimientoController(TipoMantenimientoService tipoMantenimientoService) {
        this.tipoMantenimientoService = tipoMantenimientoService;
    }

    @GetMapping
    public ResponseEntity<List<TipoMantenimientoDTO>> findAll() {
        try {
            logger.info("Obteniendo todos los tipos de mantenimiento");
            List<TipoMantenimientoDTO> tipos = tipoMantenimientoService.findAll();
            return ResponseEntity.ok(tipos);
        } catch (ServiceException e) {
            logger.error("Error al obtener tipos de mantenimiento: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoMantenimientoDTO> findById(@PathVariable Long id) {
        try {
            logger.info("Buscando tipo de mantenimiento con id: {}", id);
            TipoMantenimientoDTO dto = tipoMantenimientoService.findById(id);
            return ResponseEntity.ok(dto);
        } catch (ServiceException e) {
            logger.warn("Tipo de mantenimiento no encontrado con id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody TipoMantenimientoDTO dto) {
        try {
            logger.info("Creando nuevo tipo de mantenimiento");

            if (dto.getDescripcion() == null || dto.getDescripcion().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("La descripción es obligatoria");
            }

            TipoMantenimientoDTO created = tipoMantenimientoService.create(dto);
            logger.info("Tipo de mantenimiento creado exitosamente con id: {}", created.getIdTipoMantenimiento());
            return new ResponseEntity<>(created, HttpStatus.CREATED);

        } catch (ServiceException e) {
            logger.error("Error al crear tipo de mantenimiento: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Error inesperado al crear tipo de mantenimiento: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno del servidor");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody TipoMantenimientoDTO dto) {
        try {
            logger.info("Actualizando tipo de mantenimiento con id: {}", id);

            if (dto.getDescripcion() == null || dto.getDescripcion().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("La descripción es obligatoria");
            }

            TipoMantenimientoDTO updated = tipoMantenimientoService.update(id, dto);
            return ResponseEntity.ok(updated);

        } catch (ServiceException e) {
            logger.warn("Error al actualizar tipo de mantenimiento con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            logger.info("Eliminando tipo de mantenimiento con id: {}", id);
            tipoMantenimientoService.deleteById(id);
            logger.info("Tipo de mantenimiento eliminado exitosamente");
            return ResponseEntity.noContent().build();

        } catch (ServiceException e) {
            logger.warn("Error al eliminar tipo de mantenimiento con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}