package upeu.edu.pe.rutaflexbd.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import upeu.edu.pe.rutaflexbd.entity.TipoSoat;
import upeu.edu.pe.rutaflexbd.repository.TipoSoatRepository;
import upeu.edu.pe.rutaflexbd.mapper.TipoSoatMapper;
import upeu.edu.pe.rutaflexbd.service.service.TipoSoatService;
import upeu.edu.pe.rutaflexbd.service.base.GenericService;
import upeu.edu.pe.rutaflexbd.dto.TipoSoatDTO;
import org.hibernate.service.spi.ServiceException;

import java.util.List;
import java.util.Optional;

@Service
public class TipoSoatServiceImpl implements TipoSoatService {

    @Autowired
    private TipoSoatRepository repository;

    @Autowired
    private TipoSoatMapper mapper;

    @Override
    public TipoSoatDTO create(TipoSoatDTO dto) throws ServiceException {
        try {
            TipoSoat entity = mapper.toEntity(dto);
            TipoSoat saved = repository.save(entity);
            return mapper.toDTO(saved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear TipoSoat", e);
        }
    }

    @Override
    public TipoSoatDTO update(Long id, TipoSoatDTO dto) throws ServiceException {
        try {
            Optional<TipoSoat> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("TipoSoat no encontrado con ID: " + id);
            }
            TipoSoat entity = optional.get();
            entity.setDescripcion(dto.getDescripcion());
            TipoSoat updated = repository.save(entity);
            return mapper.toDTO(updated);
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar TipoSoat", e);
        }
    }

    @Override
    public TipoSoatDTO findById(Long id) throws ServiceException {
        try {
            Optional<TipoSoat> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("TipoSoat no encontrado con ID: " + id);
            }
            return mapper.toDTO(optional.get());
        } catch (Exception e) {
            throw new ServiceException("Error al buscar TipoSoat por ID", e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!repository.existsById(id)) {
                throw new ServiceException("TipoSoat no encontrado con ID: " + id);
            }
            repository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar TipoSoat", e);
        }
    }

    @Override
    public List<TipoSoatDTO> findAll() throws ServiceException {
        try {
            List<TipoSoat> entities = repository.findAll();
            return mapper.toDTOs(entities);
        } catch (Exception e) {
            throw new ServiceException("Error al listar TipoSoats", e);
        }
    }
}