package upeu.edu.pe.rutaflexbd.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import upeu.edu.pe.rutaflexbd.entity.Tienda;
import upeu.edu.pe.rutaflexbd.repository.TiendaRepository;
import upeu.edu.pe.rutaflexbd.mapper.TiendaMapper;
import upeu.edu.pe.rutaflexbd.service.service.TiendaService;
import upeu.edu.pe.rutaflexbd.service.base.GenericService;
import upeu.edu.pe.rutaflexbd.dto.TiendaDTO;
import org.hibernate.service.spi.ServiceException;

import java.util.List;
import java.util.Optional;

@Service
public class TiendaServiceImpl implements TiendaService {

    @Autowired
    private TiendaRepository repository;

    @Autowired
    private TiendaMapper mapper;

    @Override
    public TiendaDTO create(TiendaDTO dto) throws ServiceException {
        try {
            Tienda entity = mapper.toEntity(dto);
            Tienda saved = repository.save(entity);
            return mapper.toDTO(saved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear Tienda", e);
        }
    }

    @Override
    public TiendaDTO update(Long id, TiendaDTO dto) throws ServiceException {
        try {
            Optional<Tienda> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("Tienda no encontrada con ID: " + id);
            }
            Tienda entity = optional.get();
            entity.setDireccion(dto.getDireccion());
            entity.setNombre(dto.getNombre());
            entity.setDistrito(dto.getDistrito());
            Tienda updated = repository.save(entity);
            return mapper.toDTO(updated);
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar Tienda", e);
        }
    }

    @Override
    public TiendaDTO findById(Long id) throws ServiceException {
        try {
            Optional<Tienda> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("Tienda no encontrada con ID: " + id);
            }
            return mapper.toDTO(optional.get());
        } catch (Exception e) {
            throw new ServiceException("Error al buscar Tienda por ID", e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!repository.existsById(id)) {
                throw new ServiceException("Tienda no encontrada con ID: " + id);
            }
            repository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar Tienda", e);
        }
    }

    @Override
    public List<TiendaDTO> findAll() throws ServiceException {
        try {
            List<Tienda> entities = repository.findAll();
            return mapper.toDTOs(entities);
        } catch (Exception e) {
            throw new ServiceException("Error al listar Tiendas", e);
        }
    }
}