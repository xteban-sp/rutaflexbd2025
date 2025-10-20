package upeu.edu.pe.rutaflexbd.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import upeu.edu.pe.rutaflexbd.entity.Chofer;
import upeu.edu.pe.rutaflexbd.repository.ChoferRepository;
import upeu.edu.pe.rutaflexbd.mapper.ChoferMapper;
import upeu.edu.pe.rutaflexbd.service.service.ChoferService;
import upeu.edu.pe.rutaflexbd.service.base.GenericService;
import upeu.edu.pe.rutaflexbd.dto.ChoferDTO;
import org.hibernate.service.spi.ServiceException;

import java.util.List;
import java.util.Optional;

@Service
public class ChoferServiceImpl implements ChoferService {

    @Autowired
    private ChoferRepository repository;

    @Autowired
    private ChoferMapper mapper;

    @Override
    public ChoferDTO create(ChoferDTO dto) throws ServiceException {
        try {
            Chofer entity = mapper.toEntity(dto);
            Chofer saved = repository.save(entity);
            return mapper.toDTO(saved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear Chofer", e);
        }
    }

    @Override
    public ChoferDTO update(Long id, ChoferDTO dto) throws ServiceException {
        try {
            Optional<Chofer> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("Chofer no encontrado con ID: " + id);
            }
            Chofer entity = optional.get();
            entity.setNombres(dto.getNombres());
            entity.setApellidos(dto.getApellidos());
            entity.setDni(dto.getDni());
            entity.setLicencia(dto.getLicencia());
            entity.setTelefono(dto.getTelefono());
            Chofer updated = repository.save(entity);
            return mapper.toDTO(updated);
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar Chofer", e);
        }
    }

    @Override
    public ChoferDTO findById(Long id) throws ServiceException {
        try {
            Optional<Chofer> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("Chofer no encontrado con ID: " + id);
            }
            return mapper.toDTO(optional.get());
        } catch (Exception e) {
            throw new ServiceException("Error al buscar Chofer por ID", e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!repository.existsById(id)) {
                throw new ServiceException("Chofer no encontrado con ID: " + id);
            }
            repository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar Chofer", e);
        }
    }

    @Override
    public List<ChoferDTO> findAll() throws ServiceException {
        try {
            List<Chofer> entities = repository.findAll();
            return mapper.toDTOs(entities);
        } catch (Exception e) {
            throw new ServiceException("Error al listar Choferes", e);
        }
    }
}