package upeu.edu.pe.rutaflexbd.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import upeu.edu.pe.rutaflexbd.entity.Cliente;
import upeu.edu.pe.rutaflexbd.repository.ClienteRepository;
import upeu.edu.pe.rutaflexbd.mapper.ClienteMapper;
import upeu.edu.pe.rutaflexbd.service.service.ClienteService;
import upeu.edu.pe.rutaflexbd.service.base.GenericService;
import upeu.edu.pe.rutaflexbd.dto.ClienteDTO;
import org.hibernate.service.spi.ServiceException;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteServiceImpl implements ClienteService {

    @Autowired
    private ClienteRepository repository;

    @Autowired
    private ClienteMapper mapper;

    @Override
    public ClienteDTO create(ClienteDTO dto) throws ServiceException {
        try {
            Cliente entity = mapper.toEntity(dto);
            Cliente saved = repository.save(entity);
            return mapper.toDTO(saved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear Cliente", e);
        }
    }

    @Override
    public ClienteDTO update(Long id, ClienteDTO dto) throws ServiceException {
        try {
            Optional<Cliente> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("Cliente no encontrado con ID: " + id);
            }
            Cliente entity = optional.get();
            entity.setRuc(dto.getRuc());
            entity.setRazonSocial(dto.getRazonSocial());
            Cliente updated = repository.save(entity);
            return mapper.toDTO(updated);
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar Cliente", e);
        }
    }

    @Override
    public ClienteDTO findById(Long id) throws ServiceException {
        try {
            Optional<Cliente> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("Cliente no encontrado con ID: " + id);
            }
            return mapper.toDTO(optional.get());
        } catch (Exception e) {
            throw new ServiceException("Error al buscar Cliente por ID", e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!repository.existsById(id)) {
                throw new ServiceException("Cliente no encontrado con ID: " + id);
            }
            repository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar Cliente", e);
        }
    }

    @Override
    public List<ClienteDTO> findAll() throws ServiceException {
        try {
            List<Cliente> entities = repository.findAll();
            return mapper.toDTOs(entities);
        } catch (Exception e) {
            throw new ServiceException("Error al listar Clientes", e);
        }
    }
}