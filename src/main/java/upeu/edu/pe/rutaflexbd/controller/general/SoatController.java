package upeu.edu.pe.rutaflexbd.controller.general;

import upeu.edu.pe.rutaflexbd.dto.SoatDTO;
import upeu.edu.pe.rutaflexbd.service.service.SoatService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/soats")
@CrossOrigin(origins = "*")
public class SoatController {

    private static final Logger logger = LoggerFactory.getLogger(SoatController.class);

    private final SoatService soatService;

    public SoatController(SoatService soatService) {
        this.soatService = soatService;
    }

    @GetMapping
    public ResponseEntity<List<SoatDTO>> findAll() {
        try {
            logger.info("Obteniendo todos los SOATs");
            List<SoatDTO> soats = soatService.findAll();
            return ResponseEntity.ok(soats);
        } catch (ServiceException e) {
            logger.error("Error al obtener SOATs: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<SoatDTO> findById(@PathVariable Long id) {
        try {
            logger.info("Buscando SOAT con id: {}", id);
            SoatDTO dto = soatService.findById(id);
            return ResponseEntity.ok(dto);
        } catch (ServiceException e) {
            logger.warn("SOAT no encontrado con id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody SoatDTO dto) {
        try {
            logger.info("Creando nuevo SOAT");

            if (dto.getIdEmpresaSoat() == null) {
                return ResponseEntity.badRequest().body("El ID de la empresa SOAT es obligatorio");
            }
            if (dto.getIdVehiculo() == null) {
                return ResponseEntity.badRequest().body("El ID del vehículo es obligatorio");
            }
            if (dto.getIdTipoSoat() == null) {
                return ResponseEntity.badRequest().body("El ID del tipo de SOAT es obligatorio");
            }
            if (dto.getNroPoliza() == null || dto.getNroPoliza().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El número de póliza es obligatorio");
            }
            if (dto.getFechaInicio() == null) {
                return ResponseEntity.badRequest().body("La fecha de inicio es obligatoria");
            }
            if (dto.getFechaFin() == null) {
                return ResponseEntity.badRequest().body("La fecha de fin es obligatoria");
            }
            if (!dto.getFechaFin().isAfter(dto.getFechaInicio())) {
                return ResponseEntity.badRequest().body("La fecha de fin debe ser posterior a la fecha de inicio");
            }

            SoatDTO created = soatService.create(dto);
            logger.info("SOAT creado exitosamente con id: {}", created.getIdSoat());
            return new ResponseEntity<>(created, HttpStatus.CREATED);

        } catch (ServiceException e) {
            logger.error("Error al crear SOAT: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Error inesperado al crear SOAT: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno del servidor");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody SoatDTO dto) {
        try {
            logger.info("Actualizando SOAT con id: {}", id);

            if (dto.getNroPoliza() == null || dto.getNroPoliza().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El número de póliza es obligatorio");
            }
            if (dto.getFechaInicio() == null) {
                return ResponseEntity.badRequest().body("La fecha de inicio es obligatoria");
            }
            if (dto.getFechaFin() == null) {
                return ResponseEntity.badRequest().body("La fecha de fin es obligatoria");
            }
            if (!dto.getFechaFin().isAfter(dto.getFechaInicio())) {
                return ResponseEntity.badRequest().body("La fecha de fin debe ser posterior a la fecha de inicio");
            }

            SoatDTO updated = soatService.update(id, dto);
            return ResponseEntity.ok(updated);

        } catch (ServiceException e) {
            logger.warn("Error al actualizar SOAT con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            logger.info("Eliminando SOAT con id: {}", id);
            soatService.deleteById(id);
            logger.info("SOAT eliminado exitosamente");
            return ResponseEntity.noContent().build();

        } catch (ServiceException e) {
            logger.warn("Error al eliminar SOAT con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}