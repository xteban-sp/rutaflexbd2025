package upeu.edu.pe.rutaflexbd.controller.general;

import upeu.edu.pe.rutaflexbd.dto.DocServicioDTO;
import upeu.edu.pe.rutaflexbd.service.service.DocServicioService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doc-servicios")
@CrossOrigin(origins = "*")
public class DocServicioController {

    private static final Logger logger = LoggerFactory.getLogger(DocServicioController.class);

    private final DocServicioService docServicioService;

    public DocServicioController(DocServicioService docServicioService) {
        this.docServicioService = docServicioService;
    }

    @GetMapping
    public ResponseEntity<List<DocServicioDTO>> findAll() {
        try {
            logger.info("Obteniendo todos los documentos de servicio");
            List<DocServicioDTO> documentos = docServicioService.findAll();
            return ResponseEntity.ok(documentos);
        } catch (ServiceException e) {
            logger.error("Error al obtener documentos: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<DocServicioDTO> findById(@PathVariable Long id) {
        try {
            logger.info("Buscando documento con id: {}", id);
            DocServicioDTO dto = docServicioService.findById(id);
            return ResponseEntity.ok(dto);
        } catch (ServiceException e) {
            logger.warn("Documento no encontrado con id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody DocServicioDTO dto) {
        try {
            logger.info("Creando nuevo documento de servicio");

            if (dto.getIdServicio() == null) {
                return ResponseEntity.badRequest().body("El ID del servicio es obligatorio");
            }
            if (dto.getCodigo() == null || dto.getCodigo().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El código es obligatorio");
            }

            DocServicioDTO created = docServicioService.create(dto);
            logger.info("Documento creado exitosamente con id: {}", created.getIdDocServicio());
            return new ResponseEntity<>(created, HttpStatus.CREATED);

        } catch (ServiceException e) {
            logger.error("Error al crear documento: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Error inesperado al crear documento: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno del servidor");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody DocServicioDTO dto) {
        try {
            logger.info("Actualizando documento con id: {}", id);

            if (dto.getCodigo() == null || dto.getCodigo().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El código es obligatorio");
            }

            DocServicioDTO updated = docServicioService.update(id, dto);
            return ResponseEntity.ok(updated);

        } catch (ServiceException e) {
            logger.warn("Error al actualizar documento con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            logger.info("Eliminando documento con id: {}", id);
            docServicioService.deleteById(id);
            logger.info("Documento eliminado exitosamente");
            return ResponseEntity.noContent().build();

        } catch (ServiceException e) {
            logger.warn("Error al eliminar documento con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}