package upeu.edu.pe.rutaflexbd.controller.general;

import upeu.edu.pe.rutaflexbd.dto.TipoDocDTO;
import upeu.edu.pe.rutaflexbd.service.service.TipoDocService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tipos-doc")
@CrossOrigin(origins = "*")
public class TipoDocController {

    private static final Logger logger = LoggerFactory.getLogger(TipoDocController.class);

    private final TipoDocService tipoDocService;

    public TipoDocController(TipoDocService tipoDocService) {
        this.tipoDocService = tipoDocService;
    }

    @GetMapping
    public ResponseEntity<List<TipoDocDTO>> findAll() {
        try {
            logger.info("Obteniendo todos los tipos de documento");
            List<TipoDocDTO> tipos = tipoDocService.findAll();
            return ResponseEntity.ok(tipos);
        } catch (ServiceException e) {
            logger.error("Error al obtener tipos de documento: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoDocDTO> findById(@PathVariable Long id) {
        try {
            logger.info("Buscando tipo de documento con id: {}", id);
            TipoDocDTO dto = tipoDocService.findById(id);
            return ResponseEntity.ok(dto);
        } catch (ServiceException e) {
            logger.warn("Tipo de documento no encontrado con id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody TipoDocDTO dto) {
        try {
            logger.info("Creando nuevo tipo de documento");

            if (dto.getDescripcion() == null || dto.getDescripcion().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("La descripción es obligatoria");
            }

            TipoDocDTO created = tipoDocService.create(dto);
            logger.info("Tipo de documento creado exitosamente con id: {}", created.getIdTipoDoc());
            return new ResponseEntity<>(created, HttpStatus.CREATED);

        } catch (ServiceException e) {
            logger.error("Error al crear tipo de documento: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Error inesperado al crear tipo de documento: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno del servidor");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody TipoDocDTO dto) {
        try {
            logger.info("Actualizando tipo de documento con id: {}", id);

            if (dto.getDescripcion() == null || dto.getDescripcion().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("La descripción es obligatoria");
            }

            TipoDocDTO updated = tipoDocService.update(id, dto);
            return ResponseEntity.ok(updated);

        } catch (ServiceException e) {
            logger.warn("Error al actualizar tipo de documento con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            logger.info("Eliminando tipo de documento con id: {}", id);
            tipoDocService.deleteById(id);
            logger.info("Tipo de documento eliminado exitosamente");
            return ResponseEntity.noContent().build();

        } catch (ServiceException e) {
            logger.warn("Error al eliminar tipo de documento con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}