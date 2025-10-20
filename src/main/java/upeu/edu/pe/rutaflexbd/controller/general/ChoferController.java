package upeu.edu.pe.rutaflexbd.controller.general;

import upeu.edu.pe.rutaflexbd.dto.ChoferDTO;
import upeu.edu.pe.rutaflexbd.service.service.ChoferService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/v1/choferes")
@CrossOrigin(origins = "*")
public class ChoferController {

    private static final Logger logger = LoggerFactory.getLogger(ChoferController.class);

    private final ChoferService choferService;

    public ChoferController(ChoferService choferService) {
        this.choferService = choferService;
    }

    @GetMapping
    public ResponseEntity<List<ChoferDTO>> findAll() {
        try {
            logger.info("Obteniendo todos los choferes");
            List<ChoferDTO> choferes = choferService.findAll();
            return ResponseEntity.ok(choferes);
        } catch (ServiceException e) {
            logger.error("Error al obtener choferes: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChoferDTO> findById(@PathVariable Long id) {
        try {
            logger.info("Buscando chofer con id: {}", id);
            ChoferDTO dto = choferService.findById(id);
            return ResponseEntity.ok(dto);
        } catch (ServiceException e) {
            logger.warn("Chofer no encontrado con id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody ChoferDTO dto) {
        try {
            logger.info("Creando nuevo chofer");

            if (dto.getNombres() == null || dto.getNombres().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Los nombres son obligatorios");
            }
            if (dto.getApellidos() == null || dto.getApellidos().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Los apellidos son obligatorios");
            }
            if (dto.getDni() == null || dto.getDni().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El DNI es obligatorio");
            }
            if (dto.getLicencia() == null || dto.getLicencia().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("La licencia es obligatoria");
            }
            if (dto.getTelefono() == null || dto.getTelefono().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El teléfono es obligatorio");
            }

            ChoferDTO created = choferService.create(dto);
            logger.info("Chofer creado exitosamente con id: {}", created.getIdChofer());
            return new ResponseEntity<>(created, HttpStatus.CREATED);

        } catch (ServiceException e) {
            logger.error("Error al crear chofer: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Error inesperado al crear chofer: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno del servidor");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ChoferDTO dto) {
        try {
            logger.info("Actualizando chofer con id: {}", id);

            if (dto.getNombres() == null || dto.getNombres().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Los nombres son obligatorios");
            }
            if (dto.getApellidos() == null || dto.getApellidos().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Los apellidos son obligatorios");
            }
            if (dto.getDni() == null || dto.getDni().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El DNI es obligatorio");
            }
            if (dto.getLicencia() == null || dto.getLicencia().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("La licencia es obligatoria");
            }
            if (dto.getTelefono() == null || dto.getTelefono().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El teléfono es obligatorio");
            }

            ChoferDTO updated = choferService.update(id, dto);
            return ResponseEntity.ok(updated);

        } catch (ServiceException e) {
            logger.warn("Error al actualizar chofer con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            logger.info("Eliminando chofer con id: {}", id);
            choferService.deleteById(id);
            logger.info("Chofer eliminado exitosamente");
            return ResponseEntity.noContent().build();

        } catch (ServiceException e) {
            logger.warn("Error al eliminar chofer con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}