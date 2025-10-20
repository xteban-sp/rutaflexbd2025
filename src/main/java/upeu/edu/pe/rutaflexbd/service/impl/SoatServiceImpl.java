package upeu.edu.pe.rutaflexbd.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import upeu.edu.pe.rutaflexbd.entity.Soat;
import upeu.edu.pe.rutaflexbd.repository.SoatRepository;
import upeu.edu.pe.rutaflexbd.mapper.SoatMapper;
import upeu.edu.pe.rutaflexbd.service.service.SoatService;
import upeu.edu.pe.rutaflexbd.service.base.GenericService;
import upeu.edu.pe.rutaflexbd.dto.SoatDTO;
import org.hibernate.service.spi.ServiceException;

import java.util.List;
import java.util.Optional;

@Service
public class SoatServiceImpl implements SoatService {

    @Autowired
    private SoatRepository repository;

    @Autowired
    private SoatMapper mapper;

    @Override
    public SoatDTO create(SoatDTO dto) throws ServiceException {
        try {
            Soat entity = mapper.toEntity(dto);
            Soat saved = repository.save(entity);
            return mapper.toDTO(saved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear Soat", e);
        }
    }

    @Override
    public SoatDTO update(Long id, SoatDTO dto) throws ServiceException {
        try {
            Optional<Soat> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("Soat no encontrado con ID: " + id);
            }
            Soat entity = optional.get();
            entity.setNroPoliza(dto.getNroPoliza());
            entity.setFechaInicio(dto.getFechaInicio());
            entity.setFechaFin(dto.getFechaFin());
            // Las relaciones se manejan aparte si es necesario
            Soat updated = repository.save(entity);
            return mapper.toDTO(updated);
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar Soat", e);
        }
    }

    @Override
    public SoatDTO findById(Long id) throws ServiceException {
        try {
            Optional<Soat> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("Soat no encontrado con ID: " + id);
            }
            return mapper.toDTO(optional.get());
        } catch (Exception e) {
            throw new ServiceException("Error al buscar Soat por ID", e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!repository.existsById(id)) {
                throw new ServiceException("Soat no encontrado con ID: " + id);
            }
            repository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar Soat", e);
        }
    }

    @Override
    public List<SoatDTO> findAll() throws ServiceException {
        try {
            List<Soat> entities = repository.findAll();
            return mapper.toDTOs(entities);
        } catch (Exception e) {
            throw new ServiceException("Error al listar Soats", e);
        }
    }
}