package upeu.edu.pe.rutaflexbd.controller.general;

import upeu.edu.pe.rutaflexbd.dto.TipoUrgenciaDTO;
import upeu.edu.pe.rutaflexbd.service.service.TipoUrgenciaService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tipos-urgencia")
@CrossOrigin(origins = "*")
public class TipoUrgenciaController {

    private static final Logger logger = LoggerFactory.getLogger(TipoUrgenciaController.class);

    private final TipoUrgenciaService tipoUrgenciaService;

    public TipoUrgenciaController(TipoUrgenciaService tipoUrgenciaService) {
        this.tipoUrgenciaService = tipoUrgenciaService;
    }

    @GetMapping
    public ResponseEntity<List<TipoUrgenciaDTO>> findAll() {
        try {
            logger.info("Obteniendo todos los tipos de urgencia");
            List<TipoUrgenciaDTO> tipos = tipoUrgenciaService.findAll();
            return ResponseEntity.ok(tipos);
        } catch (ServiceException e) {
            logger.error("Error al obtener tipos de urgencia: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoUrgenciaDTO> findById(@PathVariable Long id) {
        try {
            logger.info("Buscando tipo de urgencia con id: {}", id);
            TipoUrgenciaDTO dto = tipoUrgenciaService.findById(id);
            return ResponseEntity.ok(dto);
        } catch (ServiceException e) {
            logger.warn("Tipo de urgencia no encontrado con id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody TipoUrgenciaDTO dto) {
        try {
            logger.info("Creando nuevo tipo de urgencia");

            if (dto.getDescripcion() == null || dto.getDescripcion().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("La descripción es obligatoria");
            }

            TipoUrgenciaDTO created = tipoUrgenciaService.create(dto);
            logger.info("Tipo de urgencia creado exitosamente con id: {}", created.getIdTipoUrgencia());
            return new ResponseEntity<>(created, HttpStatus.CREATED);

        } catch (ServiceException e) {
            logger.error("Error al crear tipo de urgencia: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Error inesperado al crear tipo de urgencia: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno del servidor");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody TipoUrgenciaDTO dto) {
        try {
            logger.info("Actualizando tipo de urgencia con id: {}", id);

            if (dto.getDescripcion() == null || dto.getDescripcion().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("La descripción es obligatoria");
            }

            TipoUrgenciaDTO updated = tipoUrgenciaService.update(id, dto);
            return ResponseEntity.ok(updated);

        } catch (ServiceException e) {
            logger.warn("Error al actualizar tipo de urgencia con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            logger.info("Eliminando tipo de urgencia con id: {}", id);
            tipoUrgenciaService.deleteById(id);
            logger.info("Tipo de urgencia eliminado exitosamente");
            return ResponseEntity.noContent().build();

        } catch (ServiceException e) {
            logger.warn("Error al eliminar tipo de urgencia con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}