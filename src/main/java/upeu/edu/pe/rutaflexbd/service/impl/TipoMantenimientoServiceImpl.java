package upeu.edu.pe.rutaflexbd.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import upeu.edu.pe.rutaflexbd.entity.TipoMantenimiento;
import upeu.edu.pe.rutaflexbd.repository.TipoMantenimientoRepository;
import upeu.edu.pe.rutaflexbd.mapper.TipoMantenimientoMapper;
import upeu.edu.pe.rutaflexbd.service.service.TipoMantenimientoService;
import upeu.edu.pe.rutaflexbd.service.base.GenericService;
import upeu.edu.pe.rutaflexbd.dto.TipoMantenimientoDTO;
import org.hibernate.service.spi.ServiceException;

import java.util.List;
import java.util.Optional;

@Service
public class TipoMantenimientoServiceImpl implements TipoMantenimientoService {

    @Autowired
    private TipoMantenimientoRepository repository;

    @Autowired
    private TipoMantenimientoMapper mapper;

    @Override
    public TipoMantenimientoDTO create(TipoMantenimientoDTO dto) throws ServiceException {
        try {
            TipoMantenimiento entity = mapper.toEntity(dto);
            TipoMantenimiento saved = repository.save(entity);
            return mapper.toDTO(saved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear TipoMantenimiento", e);
        }
    }

    @Override
    public TipoMantenimientoDTO update(Long id, TipoMantenimientoDTO dto) throws ServiceException {
        try {
            Optional<TipoMantenimiento> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("TipoMantenimiento no encontrado con ID: " + id);
            }
            TipoMantenimiento entity = optional.get();
            entity.setDescripcion(dto.getDescripcion());
            TipoMantenimiento updated = repository.save(entity);
            return mapper.toDTO(updated);
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar TipoMantenimiento", e);
        }
    }

    @Override
    public TipoMantenimientoDTO findById(Long id) throws ServiceException {
        try {
            Optional<TipoMantenimiento> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("TipoMantenimiento no encontrado con ID: " + id);
            }
            return mapper.toDTO(optional.get());
        } catch (Exception e) {
            throw new ServiceException("Error al buscar TipoMantenimiento por ID", e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!repository.existsById(id)) {
                throw new ServiceException("TipoMantenimiento no encontrado con ID: " + id);
            }
            repository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar TipoMantenimiento", e);
        }
    }

    @Override
    public List<TipoMantenimientoDTO> findAll() throws ServiceException {
        try {
            List<TipoMantenimiento> entities = repository.findAll();
            return mapper.toDTOs(entities);
        } catch (Exception e) {
            throw new ServiceException("Error al listar TipoMantenimientos", e);
        }
    }
}