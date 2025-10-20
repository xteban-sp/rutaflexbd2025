package upeu.edu.pe.rutaflexbd.controller.general;

import upeu.edu.pe.rutaflexbd.dto.TiendaDTO;
import upeu.edu.pe.rutaflexbd.service.service.TiendaService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tiendas")
@CrossOrigin(origins = "*")
public class TiendaController {

    private static final Logger logger = LoggerFactory.getLogger(TiendaController.class);

    private final TiendaService tiendaService;

    public TiendaController(TiendaService tiendaService) {
        this.tiendaService = tiendaService;
    }

    @GetMapping
    public ResponseEntity<List<TiendaDTO>> findAll() {
        try {
            logger.info("Obteniendo todas las tiendas");
            List<TiendaDTO> tiendas = tiendaService.findAll();
            return ResponseEntity.ok(tiendas);
        } catch (ServiceException e) {
            logger.error("Error al obtener tiendas: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<TiendaDTO> findById(@PathVariable Long id) {
        try {
            logger.info("Buscando tienda con id: {}", id);
            TiendaDTO dto = tiendaService.findById(id);
            return ResponseEntity.ok(dto);
        } catch (ServiceException e) {
            logger.warn("Tienda no encontrada con id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody TiendaDTO dto) {
        try {
            logger.info("Creando nueva tienda");

            if (dto.getDireccion() == null || dto.getDireccion().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("La dirección es obligatoria");
            }
            if (dto.getNombre() == null || dto.getNombre().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El nombre es obligatorio");
            }
            if (dto.getDistrito() == null || dto.getDistrito().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El distrito es obligatorio");
            }

            TiendaDTO created = tiendaService.create(dto);
            logger.info("Tienda creada exitosamente con id: {}", created.getIdTienda());
            return new ResponseEntity<>(created, HttpStatus.CREATED);

        } catch (ServiceException e) {
            logger.error("Error al crear tienda: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Error inesperado al crear tienda: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno del servidor");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody TiendaDTO dto) {
        try {
            logger.info("Actualizando tienda con id: {}", id);

            if (dto.getDireccion() == null || dto.getDireccion().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("La dirección es obligatoria");
            }
            if (dto.getNombre() == null || dto.getNombre().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El nombre es obligatorio");
            }
            if (dto.getDistrito() == null || dto.getDistrito().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El distrito es obligatorio");
            }

            TiendaDTO updated = tiendaService.update(id, dto);
            return ResponseEntity.ok(updated);

        } catch (ServiceException e) {
            logger.warn("Error al actualizar tienda con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            logger.info("Eliminando tienda con id: {}", id);
            tiendaService.deleteById(id);
            logger.info("Tienda eliminada exitosamente");
            return ResponseEntity.noContent().build();

        } catch (ServiceException e) {
            logger.warn("Error al eliminar tienda con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}