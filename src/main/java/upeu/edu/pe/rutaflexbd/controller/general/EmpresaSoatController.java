package upeu.edu.pe.rutaflexbd.controller.general;

import upeu.edu.pe.rutaflexbd.dto.EmpresaSoatDTO;
import upeu.edu.pe.rutaflexbd.service.service.EmpresaSoatService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/v1/empresas-soat")
@CrossOrigin(origins = "*")
public class EmpresaSoatController {

    private static final Logger logger = LoggerFactory.getLogger(EmpresaSoatController.class);

    private final EmpresaSoatService empresaSoatService;

    public EmpresaSoatController(EmpresaSoatService empresaSoatService) {
        this.empresaSoatService = empresaSoatService;
    }

    @GetMapping
    public ResponseEntity<List<EmpresaSoatDTO>> findAll() {
        try {
            logger.info("Obteniendo todas las empresas SOAT");
            List<EmpresaSoatDTO> empresas = empresaSoatService.findAll();
            return ResponseEntity.ok(empresas);
        } catch (ServiceException e) {
            logger.error("Error al obtener empresas SOAT: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmpresaSoatDTO> findById(@PathVariable Long id) {
        try {
            logger.info("Buscando empresa SOAT con id: {}", id);
            EmpresaSoatDTO dto = empresaSoatService.findById(id);
            return ResponseEntity.ok(dto);
        } catch (ServiceException e) {
            logger.warn("Empresa SOAT no encontrada con id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody EmpresaSoatDTO dto) {
        try {
            logger.info("Creando nueva empresa SOAT");

            if (dto.getNombre() == null || dto.getNombre().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El nombre es obligatorio");
            }
            if (dto.getRuc() == null || dto.getRuc().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El RUC es obligatorio");
            }

            EmpresaSoatDTO created = empresaSoatService.create(dto);
            logger.info("Empresa SOAT creada exitosamente con id: {}", created.getIdEmpresaSoat());
            return new ResponseEntity<>(created, HttpStatus.CREATED);

        } catch (ServiceException e) {
            logger.error("Error al crear empresa SOAT: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Error inesperado al crear empresa SOAT: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno del servidor");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody EmpresaSoatDTO dto) {
        try {
            logger.info("Actualizando empresa SOAT con id: {}", id);

            if (dto.getNombre() == null || dto.getNombre().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El nombre es obligatorio");
            }
            if (dto.getRuc() == null || dto.getRuc().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El RUC es obligatorio");
            }

            EmpresaSoatDTO updated = empresaSoatService.update(id, dto);
            return ResponseEntity.ok(updated);

        } catch (ServiceException e) {
            logger.warn("Error al actualizar empresa SOAT con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            logger.info("Eliminando empresa SOAT con id: {}", id);
            empresaSoatService.deleteById(id);
            logger.info("Empresa SOAT eliminada exitosamente");
            return ResponseEntity.noContent().build();

        } catch (ServiceException e) {
            logger.warn("Error al eliminar empresa SOAT con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}