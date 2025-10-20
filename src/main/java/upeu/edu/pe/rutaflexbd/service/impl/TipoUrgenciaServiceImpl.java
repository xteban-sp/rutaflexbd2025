package upeu.edu.pe.rutaflexbd.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import upeu.edu.pe.rutaflexbd.entity.TipoUrgencia;
import upeu.edu.pe.rutaflexbd.repository.TipoUrgenciaRepository;
import upeu.edu.pe.rutaflexbd.mapper.TipoUrgenciaMapper;
import upeu.edu.pe.rutaflexbd.service.service.TipoUrgenciaService;
import upeu.edu.pe.rutaflexbd.service.base.GenericService;
import upeu.edu.pe.rutaflexbd.dto.TipoUrgenciaDTO;
import org.hibernate.service.spi.ServiceException;

import java.util.List;
import java.util.Optional;

@Service
public class TipoUrgenciaServiceImpl implements TipoUrgenciaService {

    @Autowired
    private TipoUrgenciaRepository repository;

    @Autowired
    private TipoUrgenciaMapper mapper;

    @Override
    public TipoUrgenciaDTO create(TipoUrgenciaDTO dto) throws ServiceException {
        try {
            TipoUrgencia entity = mapper.toEntity(dto);
            TipoUrgencia saved = repository.save(entity);
            return mapper.toDTO(saved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear TipoUrgencia", e);
        }
    }

    @Override
    public TipoUrgenciaDTO update(Long id, TipoUrgenciaDTO dto) throws ServiceException {
        try {
            Optional<TipoUrgencia> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("TipoUrgencia no encontrado con ID: " + id);
            }
            TipoUrgencia entity = optional.get();
            entity.setDescripcion(dto.getDescripcion());
            TipoUrgencia updated = repository.save(entity);
            return mapper.toDTO(updated);
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar TipoUrgencia", e);
        }
    }

    @Override
    public TipoUrgenciaDTO findById(Long id) throws ServiceException {
        try {
            Optional<TipoUrgencia> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("TipoUrgencia no encontrado con ID: " + id);
            }
            return mapper.toDTO(optional.get());
        } catch (Exception e) {
            throw new ServiceException("Error al buscar TipoUrgencia por ID", e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!repository.existsById(id)) {
                throw new ServiceException("TipoUrgencia no encontrado con ID: " + id);
            }
            repository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar TipoUrgencia", e);
        }
    }

    @Override
    public List<TipoUrgenciaDTO> findAll() throws ServiceException {
        try {
            List<TipoUrgencia> entities = repository.findAll();
            return mapper.toDTOs(entities);
        } catch (Exception e) {
            throw new ServiceException("Error al listar TipoUrgencias", e);
        }
    }
}