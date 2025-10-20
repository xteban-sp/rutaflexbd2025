package upeu.edu.pe.rutaflexbd.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import upeu.edu.pe.rutaflexbd.entity.Vehiculo;
import upeu.edu.pe.rutaflexbd.repository.VehiculoRepository;
import upeu.edu.pe.rutaflexbd.mapper.VehiculoMapper;
import upeu.edu.pe.rutaflexbd.service.service.VehiculoService;
import upeu.edu.pe.rutaflexbd.service.base.GenericService;
import upeu.edu.pe.rutaflexbd.dto.VehiculoDTO;
import org.hibernate.service.spi.ServiceException;

import java.util.List;
import java.util.Optional;

@Service
public class VehiculoServiceImpl implements VehiculoService {

    @Autowired
    private VehiculoRepository repository;

    @Autowired
    private VehiculoMapper mapper;

    @Override
    public VehiculoDTO create(VehiculoDTO dto) throws ServiceException {
        try {
            Vehiculo entity = mapper.toEntity(dto);
            Vehiculo saved = repository.save(entity);
            return mapper.toDTO(saved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear Vehiculo", e);
        }
    }

    @Override
    public VehiculoDTO update(Long id, VehiculoDTO dto) throws ServiceException {
        try {
            Optional<Vehiculo> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("Vehiculo no encontrado con ID: " + id);
            }
            Vehiculo entity = optional.get();
            entity.setPlaca(dto.getPlaca());
            entity.setMarca(dto.getMarca());
            entity.setModelo(dto.getModelo());
            entity.setCapacidad(dto.getCapacidad());
            Vehiculo updated = repository.save(entity);
            return mapper.toDTO(updated);
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar Vehiculo", e);
        }
    }

    @Override
    public VehiculoDTO findById(Long id) throws ServiceException {
        try {
            Optional<Vehiculo> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("Vehiculo no encontrado con ID: " + id);
            }
            return mapper.toDTO(optional.get());
        } catch (Exception e) {
            throw new ServiceException("Error al buscar Vehiculo por ID", e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!repository.existsById(id)) {
                throw new ServiceException("Vehiculo no encontrado con ID: " + id);
            }
            repository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar Vehiculo", e);
        }
    }

    @Override
    public List<VehiculoDTO> findAll() throws ServiceException {
        try {
            List<Vehiculo> entities = repository.findAll();
            return mapper.toDTOs(entities);
        } catch (Exception e) {
            throw new ServiceException("Error al listar Vehiculos", e);
        }
    }
}