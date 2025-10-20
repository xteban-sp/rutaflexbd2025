package upeu.edu.pe.rutaflexbd.mapper;

import org.springframework.stereotype.Component;
import upeu.edu.pe.rutaflexbd.dto.UsuarioDTO;
import upeu.edu.pe.rutaflexbd.entity.Usuario;
import upeu.edu.pe.rutaflexbd.mapper.base.BaseMappers;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class UsuarioMapper implements BaseMappers<Usuario, UsuarioDTO> {

    @Override
    public UsuarioDTO toDTO(Usuario entity) {
        if (entity == null) return null;
        UsuarioDTO dto = new UsuarioDTO();
        dto.setIdUsuario(entity.getIdUsuario());
        dto.setUsuario(entity.getUsuario());
        dto.setEmail(entity.getEmail());
        dto.setTelefono(entity.getTelefono());
        // No incluimos 'clave' por seguridad
        return dto;
    }

    @Override
    public Usuario toEntity(UsuarioDTO dto) {
        if (dto == null) return null;
        Usuario entity = new Usuario();
        entity.setIdUsuario(dto.getIdUsuario());
        entity.setUsuario(dto.getUsuario());
        entity.setEmail(dto.getEmail());
        entity.setTelefono(dto.getTelefono());
        // La clave se maneja aparte (en servicio de registro/actualización)
        return entity;
    }

    @Override
    public List<UsuarioDTO> toDTOs(List<Usuario> list) {
        return list.stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<Usuario> toEntityList(List<UsuarioDTO> list) {
        return list.stream().map(this::toEntity).collect(Collectors.toList());
    }
}