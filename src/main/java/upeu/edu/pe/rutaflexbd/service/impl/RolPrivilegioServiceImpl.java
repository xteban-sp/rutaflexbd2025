package upeu.edu.pe.rutaflexbd.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import upeu.edu.pe.rutaflexbd.entity.RolPrivilegio;
import upeu.edu.pe.rutaflexbd.repository.RolPrivilegioRepository;
import upeu.edu.pe.rutaflexbd.mapper.RolPrivilegioMapper;
import upeu.edu.pe.rutaflexbd.service.service.RolPrivilegioService;
import upeu.edu.pe.rutaflexbd.service.base.GenericService;
import upeu.edu.pe.rutaflexbd.dto.RolPrivilegioDTO;
import org.hibernate.service.spi.ServiceException;

import java.util.List;
import java.util.Optional;

@Service
public class RolPrivilegioServiceImpl implements RolPrivilegioService {

    @Autowired
    private RolPrivilegioRepository repository;

    @Autowired
    private RolPrivilegioMapper mapper;

    @Override
    public RolPrivilegioDTO create(RolPrivilegioDTO dto) throws ServiceException {
        try {
            RolPrivilegio entity = mapper.toEntity(dto);
            RolPrivilegio saved = repository.save(entity);
            return mapper.toDTO(saved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear RolPrivilegio", e);
        }
    }

    @Override
    public RolPrivilegioDTO update(Long id, RolPrivilegioDTO dto) throws ServiceException {
        try {
            Optional<RolPrivilegio> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("RolPrivilegio no encontrado con ID: " + id);
            }
            RolPrivilegio entity = optional.get();
            // Solo se puede actualizar el rol o privilegio si es necesario
            entity.setRol(null);       // Se reasigna en el controlador si es necesario
            entity.setPrivilegio(null); // Se reasigna en el controlador si es necesario
            RolPrivilegio updated = repository.save(entity);
            return mapper.toDTO(updated);
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar RolPrivilegio", e);
        }
    }

    @Override
    public RolPrivilegioDTO findById(Long id) throws ServiceException {
        try {
            Optional<RolPrivilegio> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("RolPrivilegio no encontrado con ID: " + id);
            }
            return mapper.toDTO(optional.get());
        } catch (Exception e) {
            throw new ServiceException("Error al buscar RolPrivilegio por ID", e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!repository.existsById(id)) {
                throw new ServiceException("RolPrivilegio no encontrado con ID: " + id);
            }
            repository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar RolPrivilegio", e);
        }
    }

    @Override
    public List<RolPrivilegioDTO> findAll() throws ServiceException {
        try {
            List<RolPrivilegio> entities = repository.findAll();
            return mapper.toDTOs(entities);
        } catch (Exception e) {
            throw new ServiceException("Error al listar RolPrivilegios", e);
        }
    }
}