package upeu.edu.pe.rutaflexbd.controller.general;

import upeu.edu.pe.rutaflexbd.dto.ClienteDTO;
import upeu.edu.pe.rutaflexbd.service.service.ClienteService;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/v1/clientes")
@CrossOrigin(origins = "*")
public class ClienteController {

    private static final Logger logger = LoggerFactory.getLogger(ClienteController.class);

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public ResponseEntity<List<ClienteDTO>> findAll() {
        try {
            logger.info("Obteniendo todos los clientes");
            List<ClienteDTO> clientes = clienteService.findAll();
            return ResponseEntity.ok(clientes);
        } catch (ServiceException e) {
            logger.error("Error al obtener clientes: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteDTO> findById(@PathVariable Long id) {
        try {
            logger.info("Buscando cliente con id: {}", id);
            ClienteDTO dto = clienteService.findById(id);
            return ResponseEntity.ok(dto);
        } catch (ServiceException e) {
            logger.warn("Cliente no encontrado con id: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody ClienteDTO dto) {
        try {
            logger.info("Creando nuevo cliente");

            if (dto.getRuc() == null || dto.getRuc().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El RUC es obligatorio");
            }
            if (dto.getRazonSocial() == null || dto.getRazonSocial().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("La razón social es obligatoria");
            }

            ClienteDTO created = clienteService.create(dto);
            logger.info("Cliente creado exitosamente con id: {}", created.getIdCliente());
            return new ResponseEntity<>(created, HttpStatus.CREATED);

        } catch (ServiceException e) {
            logger.error("Error al crear cliente: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        } catch (Exception e) {
            logger.error("Error inesperado al crear cliente: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error interno del servidor");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ClienteDTO dto) {
        try {
            logger.info("Actualizando cliente con id: {}", id);

            if (dto.getRuc() == null || dto.getRuc().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("El RUC es obligatorio");
            }
            if (dto.getRazonSocial() == null || dto.getRazonSocial().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("La razón social es obligatoria");
            }

            ClienteDTO updated = clienteService.update(id, dto);
            return ResponseEntity.ok(updated);

        } catch (ServiceException e) {
            logger.warn("Error al actualizar cliente con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            logger.info("Eliminando cliente con id: {}", id);
            clienteService.deleteById(id);
            logger.info("Cliente eliminado exitosamente");
            return ResponseEntity.noContent().build();

        } catch (ServiceException e) {
            logger.warn("Error al eliminar cliente con id {}: {}", id, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}