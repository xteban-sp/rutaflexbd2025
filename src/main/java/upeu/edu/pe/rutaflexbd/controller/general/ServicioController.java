package upeu.edu.pe.rutaflexbd.controller.general;

import upeu.edu.pe.rutaflexbd.dto.ServicioDTO;
import upeu.edu.pe.rutaflexbd.service.service.ServicioService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/servicios")
@CrossOrigin(origins = "*")
public class ServicioController {

    private static final Logger logger = LoggerFactory.getLogger(ServicioController.class);

    private final ServicioService servicioService;

    public ServicioController(ServicioService servicioService) {
        this.servicioService = servicioService;
    }

    @GetMapping
    public ResponseEntity<List<ServicioDTO>> findAll() {
        try {
            logger.info("Obteniendo todos los servicios");
            List<ServicioDTO> servicios = servicioService.findAll();
            return ResponseEntity.ok(servicios);
        } catch (ServiceException e) {
            logger.error("Error al obtener servicios: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServicioDTO> findById(@PathVariable Long id) {
        try {
            logger.info("Buscando servicio con id: {}", id);
            ServicioDTO dto = servicioService.findById(id);
            return ResponseEntity.ok(dto);
        } catch (ServiceException e) {
            logger.warn("Servicio no encontrado con id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody ServicioDTO dto) {
        try {
            logger.info("Creando nuevo servicio");

            if (dto.getVehiculo() == null || dto.getVehiculo().getIdVehiculo() == null) {
                return ResponseEntity.badRequest().body("El ID del vehículo es obligatorio");
            }
            if (dto.getChofer() == null || dto.getChofer().getIdChofer() == null) {
                return ResponseEntity.badRequest().body("El ID del chofer es obligatorio");
            }
            if (dto.getCliente() == null || dto.getCliente().getIdCliente() == null) {
                return ResponseEntity.badRequest().body("El ID del cliente es obligatorio");
            }
            if (dto.getUsuario() == null || dto.getUsuario().getIdUsuario() == null) {
                return ResponseEntity.badRequest().body("El ID del usuario es obligatorio");
            }
            if (dto.getEstado() == null || dto.getEstado().getIdEstado() == null) {
                return ResponseEntity.badRequest().body("El ID del estado es obligatorio");
            }
            if (dto.getEstadoCodigo() == null || dto.getEstadoCodigo().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El código de estado es obligatorio");
            }
            if (dto.getFecha() == null) {
                return ResponseEntity.badRequest().body("La fecha es obligatoria");
            }

            ServicioDTO created = servicioService.create(dto);
            logger.info("Servicio creado exitosamente con id: {}", created.getIdServicio());
            return new ResponseEntity<>(created, HttpStatus.CREATED);

        } catch (ServiceException e) {
            logger.error("Error al crear servicio: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Error inesperado al crear servicio: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno del servidor");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ServicioDTO dto) {
        try {
            logger.info("Actualizando servicio con id: {}", id);

            if (dto.getEstadoCodigo() == null || dto.getEstadoCodigo().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El código de estado es obligatorio");
            }
            if (dto.getFecha() == null) {
                return ResponseEntity.badRequest().body("La fecha es obligatoria");
            }

            ServicioDTO updated = servicioService.update(id, dto);
            return ResponseEntity.ok(updated);

        } catch (ServiceException e) {
            logger.warn("Error al actualizar servicio con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            logger.info("Eliminando servicio con id: {}", id);
            servicioService.deleteById(id);
            logger.info("Servicio eliminado exitosamente");
            return ResponseEntity.noContent().build();

        } catch (ServiceException e) {
            logger.warn("Error al eliminar servicio con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}