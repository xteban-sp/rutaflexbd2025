package upeu.edu.pe.rutaflexbd.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import upeu.edu.pe.rutaflexbd.dto.TipoDocDTO;
import upeu.edu.pe.rutaflexbd.entity.TipoDoc;
import upeu.edu.pe.rutaflexbd.mapper.TipoDocMapper;
import upeu.edu.pe.rutaflexbd.repository.TipoDocRepository;
import upeu.edu.pe.rutaflexbd.service.service.TipoDocService;
import org.hibernate.service.spi.ServiceException;

import java.util.List;
import java.util.Optional;

@Service // ← ¡ESTA ANOTACIÓN ES CLAVE!
public class TipoDocServiceImpl implements TipoDocService {

    @Autowired
    private TipoDocRepository repository;

    @Autowired
    private TipoDocMapper mapper;

    @Override
    public TipoDocDTO create(TipoDocDTO dto) throws ServiceException {
        try {
            TipoDoc entity = mapper.toEntity(dto);
            TipoDoc saved = repository.save(entity);
            return mapper.toDTO(saved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear TipoDoc", e);
        }
    }

    @Override
    public TipoDocDTO update(Long id, TipoDocDTO dto) throws ServiceException {
        try {
            Optional<TipoDoc> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("TipoDoc no encontrado con ID: " + id);
            }
            TipoDoc entity = optional.get();
            entity.setDescripcion(dto.getDescripcion());
            TipoDoc updated = repository.save(entity);
            return mapper.toDTO(updated);
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar TipoDoc", e);
        }
    }

    @Override
    public TipoDocDTO findById(Long id) throws ServiceException {
        try {
            Optional<TipoDoc> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("TipoDoc no encontrado con ID: " + id);
            }
            return mapper.toDTO(optional.get());
        } catch (Exception e) {
            throw new ServiceException("Error al buscar TipoDoc por ID", e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!repository.existsById(id)) {
                throw new ServiceException("TipoDoc no encontrado con ID: " + id);
            }
            repository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar TipoDoc", e);
        }
    }

    @Override
    public List<TipoDocDTO> findAll() throws ServiceException {
        try {
            List<TipoDoc> entities = repository.findAll();
            return mapper.toDTOs(entities);
        } catch (Exception e) {
            throw new ServiceException("Error al listar TipoDocs", e);
        }
    }
}