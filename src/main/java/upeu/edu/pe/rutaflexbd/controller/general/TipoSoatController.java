package upeu.edu.pe.rutaflexbd.controller.general;

import upeu.edu.pe.rutaflexbd.dto.TipoSoatDTO;
import upeu.edu.pe.rutaflexbd.service.service.TipoSoatService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tipos-soat")
@CrossOrigin(origins = "*")
public class TipoSoatController {

    private static final Logger logger = LoggerFactory.getLogger(TipoSoatController.class);

    private final TipoSoatService tipoSoatService;

    public TipoSoatController(TipoSoatService tipoSoatService) {
        this.tipoSoatService = tipoSoatService;
    }

    @GetMapping
    public ResponseEntity<List<TipoSoatDTO>> findAll() {
        try {
            logger.info("Obteniendo todos los tipos de SOAT");
            List<TipoSoatDTO> tipos = tipoSoatService.findAll();
            return ResponseEntity.ok(tipos);
        } catch (ServiceException e) {
            logger.error("Error al obtener tipos de SOAT: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoSoatDTO> findById(@PathVariable Long id) {
        try {
            logger.info("Buscando tipo de SOAT con id: {}", id);
            TipoSoatDTO dto = tipoSoatService.findById(id);
            return ResponseEntity.ok(dto);
        } catch (ServiceException e) {
            logger.warn("Tipo de SOAT no encontrado con id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody TipoSoatDTO dto) {
        try {
            logger.info("Creando nuevo tipo de SOAT");

            if (dto.getDescripcion() == null || dto.getDescripcion().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("La descripción es obligatoria");
            }

            TipoSoatDTO created = tipoSoatService.create(dto);
            logger.info("Tipo de SOAT creado exitosamente con id: {}", created.getIdTipoSoat());
            return new ResponseEntity<>(created, HttpStatus.CREATED);

        } catch (ServiceException e) {
            logger.error("Error al crear tipo de SOAT: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Error inesperado al crear tipo de SOAT: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno del servidor");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody TipoSoatDTO dto) {
        try {
            logger.info("Actualizando tipo de SOAT con id: {}", id);

            if (dto.getDescripcion() == null || dto.getDescripcion().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("La descripción es obligatoria");
            }

            TipoSoatDTO updated = tipoSoatService.update(id, dto);
            return ResponseEntity.ok(updated);

        } catch (ServiceException e) {
            logger.warn("Error al actualizar tipo de SOAT con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            logger.info("Eliminando tipo de SOAT con id: {}", id);
            tipoSoatService.deleteById(id);
            logger.info("Tipo de SOAT eliminado exitosamente");
            return ResponseEntity.noContent().build();

        } catch (ServiceException e) {
            logger.warn("Error al eliminar tipo de SOAT con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}