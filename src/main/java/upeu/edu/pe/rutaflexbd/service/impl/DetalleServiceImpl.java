package upeu.edu.pe.rutaflexbd.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import upeu.edu.pe.rutaflexbd.entity.Detalle;
import upeu.edu.pe.rutaflexbd.repository.DetalleRepository;
import upeu.edu.pe.rutaflexbd.mapper.DetalleMapper;
import upeu.edu.pe.rutaflexbd.repository.EstadoRepository;
import upeu.edu.pe.rutaflexbd.repository.ServicioRepository;
import upeu.edu.pe.rutaflexbd.repository.TiendaRepository;
import upeu.edu.pe.rutaflexbd.service.service.DetalleService;
import upeu.edu.pe.rutaflexbd.service.base.GenericService;
import upeu.edu.pe.rutaflexbd.dto.DetalleDTO;
import org.hibernate.service.spi.ServiceException;

import java.util.List;
import java.util.Optional;

@Service
public class DetalleServiceImpl implements DetalleService {

    @Autowired
    private DetalleRepository repository;

    @Autowired
    private DetalleMapper mapper;
    @Autowired
    private ServicioRepository servicioRepository;
    @Autowired
    private TiendaRepository tiendaRepository;
    @Autowired
    private EstadoRepository estadoRepository;

    @Override
    public DetalleDTO create(DetalleDTO dto) throws ServiceException {
        try {
            Detalle entity = new Detalle();

            // Campos simples
            entity.setCodEntrega(dto.getCodEntrega());
            entity.setPeso(dto.getPeso());
            entity.setRuta(dto.getRuta());
            entity.setVolumenM3(dto.getVolumenM3());
            entity.setAlmacen(dto.getAlmacen());
            entity.setVhInicio(dto.getVhInicio());
            entity.setVhFinal(dto.getVhFinal());
            entity.setObservacionCliente(dto.getObservacionCliente());

            // Relaciones: solo usa los IDs
            if (dto.getServicio() != null && dto.getServicio().getIdServicio() != null) {
                entity.setServicio(servicioRepository.getReferenceById(dto.getServicio().getIdServicio()));
            }
            if (dto.getTienda() != null && dto.getTienda().getIdTienda() != null) {
                entity.setTienda(tiendaRepository.getReferenceById(dto.getTienda().getIdTienda()));
            }
            if (dto.getEstado() != null && dto.getEstado().getIdEstado() != null) {
                entity.setEstado(estadoRepository.getReferenceById(dto.getEstado().getIdEstado()));
            }

            Detalle saved = repository.save(entity);
            return mapper.toDTO(saved); // ← Aquí SÍ usas el mapper (para la respuesta)

        } catch (Exception e) {
            throw new ServiceException("Error al crear Detalle", e);
        }
    }

    @Override
    public DetalleDTO update(Long id, DetalleDTO dto) throws ServiceException {
        try {
            Optional<Detalle> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("Detalle no encontrado con ID: " + id);
            }
            Detalle entity = optional.get();
            entity.setCodEntrega(dto.getCodEntrega());
            entity.setPeso(dto.getPeso());
            entity.setRuta(dto.getRuta());
            entity.setVolumenM3(dto.getVolumenM3());
            entity.setAlmacen(dto.getAlmacen());
            entity.setVhInicio(dto.getVhInicio());
            entity.setVhFinal(dto.getVhFinal());
            entity.setObservacionCliente(dto.getObservacionCliente());
            // Las relaciones se manejan aparte si es necesario
            Detalle updated = repository.save(entity);
            return mapper.toDTO(updated);
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar Detalle", e);
        }
    }

    @Override
    public DetalleDTO findById(Long id) throws ServiceException {
        try {
            Optional<Detalle> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("Detalle no encontrado con ID: " + id);
            }
            return mapper.toDTO(optional.get());
        } catch (Exception e) {
            throw new ServiceException("Error al buscar Detalle por ID", e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!repository.existsById(id)) {
                throw new ServiceException("Detalle no encontrado con ID: " + id);
            }
            repository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar Detalle", e);
        }
    }

    @Override
    public List<DetalleDTO> findAll() throws ServiceException {
        try {
            List<Detalle> entities = repository.findAll();
            return mapper.toDTOs(entities);
        } catch (Exception e) {
            throw new ServiceException("Error al listar Detalles", e);
        }
    }
}