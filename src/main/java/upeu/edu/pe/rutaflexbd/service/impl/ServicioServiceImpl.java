package upeu.edu.pe.rutaflexbd.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import upeu.edu.pe.rutaflexbd.entity.Servicio;
import upeu.edu.pe.rutaflexbd.repository.ServicioRepository;
import upeu.edu.pe.rutaflexbd.mapper.ServicioMapper;
import upeu.edu.pe.rutaflexbd.service.service.ServicioService;
import upeu.edu.pe.rutaflexbd.service.base.GenericService;
import upeu.edu.pe.rutaflexbd.dto.ServicioDTO;
import org.hibernate.service.spi.ServiceException;

import java.util.List;
import java.util.Optional;

@Service
public class ServicioServiceImpl implements ServicioService {

    @Autowired
    private ServicioRepository repository;

    @Autowired
    private ServicioMapper mapper;

    @Override
    public ServicioDTO create(ServicioDTO dto) throws ServiceException {
        try {
            Servicio entity = mapper.toEntity(dto);
            Servicio saved = repository.save(entity);
            return mapper.toDTO(saved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear Servicio", e);
        }
    }

    @Override
    public ServicioDTO update(Long id, ServicioDTO dto) throws ServiceException {
        try {
            Optional<Servicio> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("Servicio no encontrado con ID: " + id);
            }
            Servicio entity = optional.get();
            entity.setEstadoCodigo(dto.getEstadoCodigo());
            entity.setObservacion(dto.getObservacion());
            entity.setFecha(dto.getFecha());
            // Las relaciones se manejan aparte si es necesario
            Servicio updated = repository.save(entity);
            return mapper.toDTO(updated);
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar Servicio", e);
        }
    }

    @Override
    public ServicioDTO findById(Long id) throws ServiceException {
        try {
            Optional<Servicio> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("Servicio no encontrado con ID: " + id);
            }
            return mapper.toDTO(optional.get());
        } catch (Exception e) {
            throw new ServiceException("Error al buscar Servicio por ID", e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!repository.existsById(id)) {
                throw new ServiceException("Servicio no encontrado con ID: " + id);
            }
            repository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar Servicio", e);
        }
    }

    @Override
    public List<ServicioDTO> findAll() throws ServiceException {
        try {
            List<Servicio> entities = repository.findAll();
            return mapper.toDTOs(entities);
        } catch (Exception e) {
            throw new ServiceException("Error al listar Servicios", e);
        }
    }
}