package upeu.edu.pe.rutaflexbd.controller.general;

import upeu.edu.pe.rutaflexbd.dto.DetalleDTO;
import upeu.edu.pe.rutaflexbd.service.service.DetalleService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/v1/detalles")
@CrossOrigin(origins = "*")
public class DetalleController {

    private static final Logger logger = LoggerFactory.getLogger(DetalleController.class);

    private final DetalleService detalleService;

    public DetalleController(DetalleService detalleService) {
        this.detalleService = detalleService;
    }

    @GetMapping
    public ResponseEntity<List<DetalleDTO>> findAll() {
        try {
            logger.info("Obteniendo todos los detalles");
            List<DetalleDTO> detalles = detalleService.findAll();
            return ResponseEntity.ok(detalles);
        } catch (ServiceException e) {
            logger.error("Error al obtener detalles: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetalleDTO> findById(@PathVariable Long id) {
        try {
            logger.info("Buscando detalle con id: {}", id);
            DetalleDTO dto = detalleService.findById(id);
            return ResponseEntity.ok(dto);
        } catch (ServiceException e) {
            logger.warn("Detalle no encontrado con id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody DetalleDTO dto) {
        try {
            logger.info("Creando nuevo detalle");

            if (dto.getCodEntrega() == null || dto.getCodEntrega().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El código de entrega es obligatorio");
            }
            if (dto.getPeso() == null || dto.getPeso() <= 0) {
                return ResponseEntity.badRequest().body("El peso debe ser un número positivo");
            }
            if (dto.getRuta() == null || dto.getRuta().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("La ruta es obligatoria");
            }
            if (dto.getVolumenM3() == null || dto.getVolumenM3() <= 0) {
                return ResponseEntity.badRequest().body("El volumen debe ser un número positivo");
            }
            if (dto.getTienda() == null || dto.getTienda().getIdTienda() == null) {
                return ResponseEntity.badRequest().body("El ID de la tienda es obligatorio");
            }
            if (dto.getEstado() == null || dto.getEstado().getIdEstado() == null) {
                return ResponseEntity.badRequest().body("El ID del estado es obligatorio");
            }

            DetalleDTO created = detalleService.create(dto);
            logger.info("Detalle creado exitosamente con id: {}", created.getIdDetalle());
            return new ResponseEntity<>(created, HttpStatus.CREATED);

        } catch (ServiceException e) {
            logger.error("Error al crear detalle: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Error inesperado al crear detalle: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno del servidor");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody DetalleDTO dto) {
        try {
            logger.info("Actualizando detalle con id: {}", id);

            if (dto.getCodEntrega() == null || dto.getCodEntrega().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El código de entrega es obligatorio");
            }
            if (dto.getPeso() == null || dto.getPeso() <= 0) {
                return ResponseEntity.badRequest().body("El peso debe ser un número positivo");
            }
            if (dto.getRuta() == null || dto.getRuta().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("La ruta es obligatoria");
            }
            if (dto.getVolumenM3() == null || dto.getVolumenM3() <= 0) {
                return ResponseEntity.badRequest().body("El volumen debe ser un número positivo");
            }

            DetalleDTO updated = detalleService.update(id, dto);
            return ResponseEntity.ok(updated);

        } catch (ServiceException e) {
            logger.warn("Error al actualizar detalle con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            logger.info("Eliminando detalle con id: {}", id);
            detalleService.deleteById(id);
            logger.info("Detalle eliminado exitosamente");
            return ResponseEntity.noContent().build();

        } catch (ServiceException e) {
            logger.warn("Error al eliminar detalle con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}