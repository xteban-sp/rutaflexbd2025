package upeu.edu.pe.rutaflexbd.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import upeu.edu.pe.rutaflexbd.entity.Privilegio;
import upeu.edu.pe.rutaflexbd.repository.PrivilegioRepository;
import upeu.edu.pe.rutaflexbd.mapper.PrivilegioMapper;
import upeu.edu.pe.rutaflexbd.service.service.PrivilegioService;
import upeu.edu.pe.rutaflexbd.service.base.GenericService;
import upeu.edu.pe.rutaflexbd.dto.PrivilegioDTO;
import org.hibernate.service.spi.ServiceException;

import java.util.List;
import java.util.Optional;

@Service
public class PrivilegioServiceImpl implements PrivilegioService {

    @Autowired
    private PrivilegioRepository repository;

    @Autowired
    private PrivilegioMapper mapper;

    @Override
    public PrivilegioDTO create(PrivilegioDTO dto) throws ServiceException {
        try {
            Privilegio entity = mapper.toEntity(dto);
            Privilegio saved = repository.save(entity);
            return mapper.toDTO(saved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear Privilegio", e);
        }
    }

    @Override
    public PrivilegioDTO update(Long id, PrivilegioDTO dto) throws ServiceException {
        try {
            Optional<Privilegio> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("Privilegio no encontrado con ID: " + id);
            }
            Privilegio entity = optional.get();
            entity.setDescripcion(dto.getDescripcion());
            Privilegio updated = repository.save(entity);
            return mapper.toDTO(updated);
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar Privilegio", e);
        }
    }

    @Override
    public PrivilegioDTO findById(Long id) throws ServiceException {
        try {
            Optional<Privilegio> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("Privilegio no encontrado con ID: " + id);
            }
            return mapper.toDTO(optional.get());
        } catch (Exception e) {
            throw new ServiceException("Error al buscar Privilegio por ID", e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!repository.existsById(id)) {
                throw new ServiceException("Privilegio no encontrado con ID: " + id);
            }
            repository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar Privilegio", e);
        }
    }

    @Override
    public List<PrivilegioDTO> findAll() throws ServiceException {
        try {
            List<Privilegio> entities = repository.findAll();
            return mapper.toDTOs(entities);
        } catch (Exception e) {
            throw new ServiceException("Error al listar Privilegios", e);
        }
    }
}