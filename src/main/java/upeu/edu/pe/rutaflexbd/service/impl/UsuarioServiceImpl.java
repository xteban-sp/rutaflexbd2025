package upeu.edu.pe.rutaflexbd.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import upeu.edu.pe.rutaflexbd.entity.Usuario;
import upeu.edu.pe.rutaflexbd.repository.UsuarioRepository;
import upeu.edu.pe.rutaflexbd.mapper.UsuarioMapper;
import upeu.edu.pe.rutaflexbd.service.service.UsuarioService;
import upeu.edu.pe.rutaflexbd.service.base.GenericService;
import upeu.edu.pe.rutaflexbd.dto.UsuarioDTO;
import org.hibernate.service.spi.ServiceException;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    @Autowired
    private UsuarioMapper mapper;

    @Override
    public UsuarioDTO create(UsuarioDTO dto) throws ServiceException {
        try {
            // Validar que no exista usuario o email duplicado
            if (repository.existsByUsuario(dto.getUsuario())) {
                throw new ServiceException("El nombre de usuario ya existe");
            }
            if (repository.existsByEmail(dto.getEmail())) {
                throw new ServiceException("El email ya está registrado");
            }

            Usuario entity = mapper.toEntity(dto);
            Usuario saved = repository.save(entity);
            return mapper.toDTO(saved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear Usuario", e);
        }
    }

    @Override
    public UsuarioDTO update(Long id, UsuarioDTO dto) throws ServiceException {
        try {
            Optional<Usuario> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("Usuario no encontrado con ID: " + id);
            }
            Usuario entity = optional.get();

            // Validar duplicados solo si cambian
            if (!entity.getUsuario().equals(dto.getUsuario()) && repository.existsByUsuario(dto.getUsuario())) {
                throw new ServiceException("El nombre de usuario ya existe");
            }
            if (!entity.getEmail().equals(dto.getEmail()) && repository.existsByEmail(dto.getEmail())) {
                throw new ServiceException("El email ya está registrado");
            }

            entity.setUsuario(dto.getUsuario());
            entity.setEmail(dto.getEmail());
            entity.setTelefono(dto.getTelefono());
            // No actualizamos clave aquí (se maneja en otro método si es necesario)
            Usuario updated = repository.save(entity);
            return mapper.toDTO(updated);
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar Usuario", e);
        }
    }

    @Override
    public UsuarioDTO findById(Long id) throws ServiceException {
        try {
            Optional<Usuario> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("Usuario no encontrado con ID: " + id);
            }
            return mapper.toDTO(optional.get());
        } catch (Exception e) {
            throw new ServiceException("Error al buscar Usuario por ID", e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!repository.existsById(id)) {
                throw new ServiceException("Usuario no encontrado con ID: " + id);
            }
            repository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar Usuario", e);
        }
    }

    @Override
    public List<UsuarioDTO> findAll() throws ServiceException {
        try {
            List<Usuario> entities = repository.findAll();
            return mapper.toDTOs(entities);
        } catch (Exception e) {
            throw new ServiceException("Error al listar Usuarios", e);
        }
    }
}