package upeu.edu.pe.rutaflexbd.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import upeu.edu.pe.rutaflexbd.entity.Rol;
import upeu.edu.pe.rutaflexbd.repository.RolRepository;
import upeu.edu.pe.rutaflexbd.mapper.RolMapper;
import upeu.edu.pe.rutaflexbd.service.service.RolService;
import upeu.edu.pe.rutaflexbd.service.base.GenericService;
import upeu.edu.pe.rutaflexbd.dto.RolDTO;
import org.hibernate.service.spi.ServiceException;

import java.util.List;
import java.util.Optional;

@Service
public class RolServiceImpl implements RolService {

    @Autowired
    private RolRepository repository;

    @Autowired
    private RolMapper mapper;

    @Override
    public RolDTO create(RolDTO dto) throws ServiceException {
        try {
            Rol entity = mapper.toEntity(dto);
            Rol saved = repository.save(entity);
            return mapper.toDTO(saved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear Rol", e);
        }
    }

    @Override
    public RolDTO update(Long id, RolDTO dto) throws ServiceException {
        try {
            Optional<Rol> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("Rol no encontrado con ID: " + id);
            }
            Rol entity = optional.get();
            entity.setDescripcion(dto.getDescripcion());
            Rol updated = repository.save(entity);
            return mapper.toDTO(updated);
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar Rol", e);
        }
    }

    @Override
    public RolDTO findById(Long id) throws ServiceException {
        try {
            Optional<Rol> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("Rol no encontrado con ID: " + id);
            }
            return mapper.toDTO(optional.get());
        } catch (Exception e) {
            throw new ServiceException("Error al buscar Rol por ID", e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!repository.existsById(id)) {
                throw new ServiceException("Rol no encontrado con ID: " + id);
            }
            repository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar Rol", e);
        }
    }

    @Override
    public List<RolDTO> findAll() throws ServiceException {
        try {
            List<Rol> entities = repository.findAll();
            return mapper.toDTOs(entities);
        } catch (Exception e) {
            throw new ServiceException("Error al listar Roles", e);
        }
    }
}