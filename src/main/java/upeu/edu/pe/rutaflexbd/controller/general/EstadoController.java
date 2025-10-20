package upeu.edu.pe.rutaflexbd.controller.general;

import upeu.edu.pe.rutaflexbd.dto.EstadoDTO;
import upeu.edu.pe.rutaflexbd.service.service.EstadoService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/v1/estados")
@CrossOrigin(origins = "*")
public class EstadoController {

    private static final Logger logger = LoggerFactory.getLogger(EstadoController.class);

    private final EstadoService estadoService;

    public EstadoController(EstadoService estadoService) {
        this.estadoService = estadoService;
    }

    @GetMapping
    public ResponseEntity<List<EstadoDTO>> findAll() {
        try {
            logger.info("Obteniendo todos los estados");
            List<EstadoDTO> estados = estadoService.findAll();
            return ResponseEntity.ok(estados);
        } catch (ServiceException e) {
            logger.error("Error al obtener estados: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<EstadoDTO> findById(@PathVariable Long id) {
        try {
            logger.info("Buscando estado con id: {}", id);
            EstadoDTO dto = estadoService.findById(id);
            return ResponseEntity.ok(dto);
        } catch (ServiceException e) {
            logger.warn("Estado no encontrado con id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody EstadoDTO dto) {
        try {
            logger.info("Creando nuevo estado");

            if (dto.getDescripcion() == null || dto.getDescripcion().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("La descripción es obligatoria");
            }
            if (dto.getTipo() == null || dto.getTipo().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El tipo es obligatorio");
            }

            EstadoDTO created = estadoService.create(dto);
            logger.info("Estado creado exitosamente con id: {}", created.getIdEstado());
            return new ResponseEntity<>(created, HttpStatus.CREATED);

        } catch (ServiceException e) {
            logger.error("Error al crear estado: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Error inesperado al crear estado: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno del servidor");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody EstadoDTO dto) {
        try {
            logger.info("Actualizando estado con id: {}", id);

            if (dto.getDescripcion() == null || dto.getDescripcion().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("La descripción es obligatoria");
            }
            if (dto.getTipo() == null || dto.getTipo().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El tipo es obligatorio");
            }

            EstadoDTO updated = estadoService.update(id, dto);
            return ResponseEntity.ok(updated);

        } catch (ServiceException e) {
            logger.warn("Error al actualizar estado con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            logger.info("Eliminando estado con id: {}", id);
            estadoService.deleteById(id);
            logger.info("Estado eliminado exitosamente");
            return ResponseEntity.noContent().build();

        } catch (ServiceException e) {
            logger.warn("Error al eliminar estado con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}