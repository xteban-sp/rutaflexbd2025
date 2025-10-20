package upeu.edu.pe.rutaflexbd.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import upeu.edu.pe.rutaflexbd.entity.Estado;
import upeu.edu.pe.rutaflexbd.repository.EstadoRepository;
import upeu.edu.pe.rutaflexbd.mapper.EstadoMapper;
import upeu.edu.pe.rutaflexbd.service.service.EstadoService;
import upeu.edu.pe.rutaflexbd.service.base.GenericService;
import upeu.edu.pe.rutaflexbd.dto.EstadoDTO;
import org.hibernate.service.spi.ServiceException;

import java.util.List;
import java.util.Optional;

@Service
public class EstadoServiceImpl implements EstadoService {

    @Autowired
    private EstadoRepository repository;

    @Autowired
    private EstadoMapper mapper;

    @Override
    public EstadoDTO create(EstadoDTO dto) throws ServiceException {
        try {
            Estado entity = mapper.toEntity(dto);
            Estado saved = repository.save(entity);
            return mapper.toDTO(saved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear Estado", e);
        }
    }

    @Override
    public EstadoDTO update(Long id, EstadoDTO dto) throws ServiceException {
        try {
            Optional<Estado> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("Estado no encontrado con ID: " + id);
            }
            Estado entity = optional.get();
            entity.setDescripcion(dto.getDescripcion());
            entity.setTipo(dto.getTipo());
            Estado updated = repository.save(entity);
            return mapper.toDTO(updated);
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar Estado", e);
        }
    }

    @Override
    public EstadoDTO findById(Long id) throws ServiceException {
        try {
            Optional<Estado> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("Estado no encontrado con ID: " + id);
            }
            return mapper.toDTO(optional.get());
        } catch (Exception e) {
            throw new ServiceException("Error al buscar Estado por ID", e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!repository.existsById(id)) {
                throw new ServiceException("Estado no encontrado con ID: " + id);
            }
            repository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar Estado", e);
        }
    }

    @Override
    public List<EstadoDTO> findAll() throws ServiceException {
        try {
            List<Estado> entities = repository.findAll();
            return mapper.toDTOs(entities);
        } catch (Exception e) {
            throw new ServiceException("Error al listar Estados", e);
        }
    }
}