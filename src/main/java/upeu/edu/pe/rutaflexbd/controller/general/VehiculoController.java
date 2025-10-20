package upeu.edu.pe.rutaflexbd.controller.general;

import upeu.edu.pe.rutaflexbd.dto.VehiculoDTO;
import upeu.edu.pe.rutaflexbd.service.service.VehiculoService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/v1/vehiculos")
@CrossOrigin(origins = "*")
public class VehiculoController {

    private static final Logger logger = LoggerFactory.getLogger(VehiculoController.class);

    private final VehiculoService vehiculoService;

    public VehiculoController(VehiculoService vehiculoService) {
        this.vehiculoService = vehiculoService;
    }

    @GetMapping
    public ResponseEntity<List<VehiculoDTO>> findAll() {
        try {
            logger.info("Obteniendo todos los vehículos");
            List<VehiculoDTO> vehiculos = vehiculoService.findAll();
            return ResponseEntity.ok(vehiculos);
        } catch (ServiceException e) {
            logger.error("Error al obtener vehículos: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<VehiculoDTO> findById(@PathVariable Long id) {
        try {
            logger.info("Buscando vehículo con id: {}", id);
            VehiculoDTO dto = vehiculoService.findById(id);
            return ResponseEntity.ok(dto);
        } catch (ServiceException e) {
            logger.warn("Vehículo no encontrado con id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody VehiculoDTO dto) {
        try {
            logger.info("Creando nuevo vehículo");

            if (dto.getPlaca() == null || dto.getPlaca().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("La placa es obligatoria");
            }
            if (dto.getMarca() == null || dto.getMarca().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("La marca es obligatoria");
            }
            if (dto.getModelo() == null || dto.getModelo().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El modelo es obligatorio");
            }
            if (dto.getCapacidad() == null || dto.getCapacidad() <= 0) {
                return ResponseEntity.badRequest().body("La capacidad debe ser un número positivo");
            }

            VehiculoDTO created = vehiculoService.create(dto);
            logger.info("Vehículo creado exitosamente con id: {}", created.getIdVehiculo());
            return new ResponseEntity<>(created, HttpStatus.CREATED);

        } catch (ServiceException e) {
            logger.error("Error al crear vehículo: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Error inesperado al crear vehículo: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno del servidor");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody VehiculoDTO dto) {
        try {
            logger.info("Actualizando vehículo con id: {}", id);

            if (dto.getPlaca() == null || dto.getPlaca().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("La placa es obligatoria");
            }
            if (dto.getMarca() == null || dto.getMarca().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("La marca es obligatoria");
            }
            if (dto.getModelo() == null || dto.getModelo().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El modelo es obligatorio");
            }
            if (dto.getCapacidad() == null || dto.getCapacidad() <= 0) {
                return ResponseEntity.badRequest().body("La capacidad debe ser un número positivo");
            }

            VehiculoDTO updated = vehiculoService.update(id, dto);
            return ResponseEntity.ok(updated);

        } catch (ServiceException e) {
            logger.warn("Error al actualizar vehículo con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            logger.info("Eliminando vehículo con id: {}", id);
            vehiculoService.deleteById(id);
            logger.info("Vehículo eliminado exitosamente");
            return ResponseEntity.noContent().build();

        } catch (ServiceException e) {
            logger.warn("Error al eliminar vehículo con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}