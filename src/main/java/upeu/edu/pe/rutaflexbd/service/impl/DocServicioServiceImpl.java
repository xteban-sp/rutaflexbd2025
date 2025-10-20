package upeu.edu.pe.rutaflexbd.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import upeu.edu.pe.rutaflexbd.entity.DocServicio;
import upeu.edu.pe.rutaflexbd.repository.DocServicioRepository;
import upeu.edu.pe.rutaflexbd.mapper.DocServicioMapper;
import upeu.edu.pe.rutaflexbd.service.service.DocServicioService;
import upeu.edu.pe.rutaflexbd.service.base.GenericService;
import upeu.edu.pe.rutaflexbd.dto.DocServicioDTO;
import org.hibernate.service.spi.ServiceException;

import java.util.List;
import java.util.Optional;

@Service
public class DocServicioServiceImpl implements DocServicioService {

    @Autowired
    private DocServicioRepository repository;

    @Autowired
    private DocServicioMapper mapper;

    @Override
    public DocServicioDTO create(DocServicioDTO dto) throws ServiceException {
        try {
            DocServicio entity = mapper.toEntity(dto);
            DocServicio saved = repository.save(entity);
            return mapper.toDTO(saved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear DocServicio", e);
        }
    }

    @Override
    public DocServicioDTO update(Long id, DocServicioDTO dto) throws ServiceException {
        try {
            Optional<DocServicio> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("DocServicio no encontrado con ID: " + id);
            }
            DocServicio entity = optional.get();
            entity.setCodigo(dto.getCodigo());
            // Las relaciones se manejan aparte si es necesario
            DocServicio updated = repository.save(entity);
            return mapper.toDTO(updated);
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar DocServicio", e);
        }
    }

    @Override
    public DocServicioDTO findById(Long id) throws ServiceException {
        try {
            Optional<DocServicio> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("DocServicio no encontrado con ID: " + id);
            }
            return mapper.toDTO(optional.get());
        } catch (Exception e) {
            throw new ServiceException("Error al buscar DocServicio por ID", e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!repository.existsById(id)) {
                throw new ServiceException("DocServicio no encontrado con ID: " + id);
            }
            repository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar DocServicio", e);
        }
    }

    @Override
    public List<DocServicioDTO> findAll() throws ServiceException {
        try {
            List<DocServicio> entities = repository.findAll();
            return mapper.toDTOs(entities);
        } catch (Exception e) {
            throw new ServiceException("Error al listar DocServicios", e);
        }
    }
}