package upeu.edu.pe.rutaflexbd.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import upeu.edu.pe.rutaflexbd.entity.Mantenimiento;
import upeu.edu.pe.rutaflexbd.repository.MantenimientoRepository;
import upeu.edu.pe.rutaflexbd.mapper.MantenimientoMapper;
import upeu.edu.pe.rutaflexbd.service.service.MantenimientoService;
import upeu.edu.pe.rutaflexbd.service.base.GenericService;
import upeu.edu.pe.rutaflexbd.dto.MantenimientoDTO;
import org.hibernate.service.spi.ServiceException;

import java.util.List;
import java.util.Optional;

@Service
public class MantenimientoServiceImpl implements MantenimientoService {

    @Autowired
    private MantenimientoRepository repository;

    @Autowired
    private MantenimientoMapper mapper;

    @Override
    public MantenimientoDTO create(MantenimientoDTO dto) throws ServiceException {
        try {
            Mantenimiento entity = mapper.toEntity(dto);
            Mantenimiento saved = repository.save(entity);
            return mapper.toDTO(saved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear Mantenimiento", e);
        }
    }

    @Override
    public MantenimientoDTO update(Long id, MantenimientoDTO dto) throws ServiceException {
        try {
            Optional<Mantenimiento> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("Mantenimiento no encontrado con ID: " + id);
            }
            Mantenimiento entity = optional.get();
            entity.setFecha(dto.getFecha());
            entity.setDiagnostico(dto.getDiagnostico());
            // Las relaciones se manejan aparte si es necesario
            Mantenimiento updated = repository.save(entity);
            return mapper.toDTO(updated);
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar Mantenimiento", e);
        }
    }

    @Override
    public MantenimientoDTO findById(Long id) throws ServiceException {
        try {
            Optional<Mantenimiento> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("Mantenimiento no encontrado con ID: " + id);
            }
            return mapper.toDTO(optional.get());
        } catch (Exception e) {
            throw new ServiceException("Error al buscar Mantenimiento por ID", e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!repository.existsById(id)) {
                throw new ServiceException("Mantenimiento no encontrado con ID: " + id);
            }
            repository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar Mantenimiento", e);
        }
    }

    @Override
    public List<MantenimientoDTO> findAll() throws ServiceException {
        try {
            List<Mantenimiento> entities = repository.findAll();
            return mapper.toDTOs(entities);
        } catch (Exception e) {
            throw new ServiceException("Error al listar Mantenimientos", e);
        }
    }
}