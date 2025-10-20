package upeu.edu.pe.rutaflexbd.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import upeu.edu.pe.rutaflexbd.entity.UsuarioRol;
import upeu.edu.pe.rutaflexbd.repository.UsuarioRolRepository;
import upeu.edu.pe.rutaflexbd.mapper.UsuarioRolMapper;
import upeu.edu.pe.rutaflexbd.service.service.UsuarioRolService;
import upeu.edu.pe.rutaflexbd.service.base.GenericService;
import upeu.edu.pe.rutaflexbd.dto.UsuarioRolDTO;
import org.hibernate.service.spi.ServiceException;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioRolServiceImpl implements UsuarioRolService {

    @Autowired
    private UsuarioRolRepository repository;

    @Autowired
    private UsuarioRolMapper mapper;

    @Override
    public UsuarioRolDTO create(UsuarioRolDTO dto) throws ServiceException {
        try {
            UsuarioRol entity = mapper.toEntity(dto);
            UsuarioRol saved = repository.save(entity);
            return mapper.toDTO(saved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear UsuarioRol", e);
        }
    }

    @Override
    public UsuarioRolDTO update(Long id, UsuarioRolDTO dto) throws ServiceException {
        try {
            Optional<UsuarioRol> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("UsuarioRol no encontrado con ID: " + id);
            }
            UsuarioRol entity = optional.get();
            // Solo se puede actualizar el rol o usuario si es necesario
            entity.setUsuario(null); // Se reasigna en el controlador si es necesario
            entity.setRol(null);      // Se reasigna en el controlador si es necesario
            UsuarioRol updated = repository.save(entity);
            return mapper.toDTO(updated);
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar UsuarioRol", e);
        }
    }

    @Override
    public UsuarioRolDTO findById(Long id) throws ServiceException {
        try {
            Optional<UsuarioRol> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("UsuarioRol no encontrado con ID: " + id);
            }
            return mapper.toDTO(optional.get());
        } catch (Exception e) {
            throw new ServiceException("Error al buscar UsuarioRol por ID", e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!repository.existsById(id)) {
                throw new ServiceException("UsuarioRol no encontrado con ID: " + id);
            }
            repository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar UsuarioRol", e);
        }
    }

    @Override
    public List<UsuarioRolDTO> findAll() throws ServiceException {
        try {
            List<UsuarioRol> entities = repository.findAll();
            return mapper.toDTOs(entities);
        } catch (Exception e) {
            throw new ServiceException("Error al listar UsuarioRoles", e);
        }
    }
}