package upeu.edu.pe.rutaflexbd.mapper;

import org.springframework.stereotype.Component;
import upeu.edu.pe.rutaflexbd.dto.UsuarioRolDTO;
import upeu.edu.pe.rutaflexbd.entity.UsuarioRol;
import upeu.edu.pe.rutaflexbd.mapper.base.BaseMappers;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class UsuarioRolMapper implements BaseMappers<UsuarioRol, UsuarioRolDTO> {

    @Override
    public UsuarioRolDTO toDTO(UsuarioRol entity) {
        if (entity == null) return null;
        UsuarioRolDTO dto = new UsuarioRolDTO();
        dto.setIdUsuarioRol(entity.getIdUsuarioRol());
        dto.setIdUsuario(entity.getUsuario() != null ? entity.getUsuario().getIdUsuario() : null);
        dto.setIdRol(entity.getRol() != null ? entity.getRol().getIdRol() : null);
        return dto;
    }

    @Override
    public UsuarioRol toEntity(UsuarioRolDTO dto) {
        if (dto == null) return null;
        UsuarioRol entity = new UsuarioRol();
        entity.setIdUsuarioRol(dto.getIdUsuarioRol());
        // Las relaciones se asignan en el servicio
        return entity;
    }

    @Override
    public List<UsuarioRolDTO> toDTOs(List<UsuarioRol> list) {
        return list.stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<UsuarioRol> toEntityList(List<UsuarioRolDTO> list) {
        return list.stream().map(this::toEntity).collect(Collectors.toList());
    }
}