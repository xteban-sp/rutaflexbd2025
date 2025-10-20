package upeu.edu.pe.rutaflexbd.mapper;

import org.springframework.stereotype.Component;
import upeu.edu.pe.rutaflexbd.dto.RolDTO;
import upeu.edu.pe.rutaflexbd.entity.Rol;
import upeu.edu.pe.rutaflexbd.mapper.base.BaseMappers;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class RolMapper implements BaseMappers<Rol, RolDTO> {

    @Override
    public RolDTO toDTO(Rol entity) {
        if (entity == null) return null;
        RolDTO dto = new RolDTO();
        dto.setIdRol(entity.getIdRol());
        dto.setDescripcion(entity.getDescripcion());
        return dto;
    }

    @Override
    public Rol toEntity(RolDTO dto) {
        if (dto == null) return null;
        Rol entity = new Rol();
        entity.setIdRol(dto.getIdRol());
        entity.setDescripcion(dto.getDescripcion());
        return entity;
    }

    @Override
    public List<RolDTO> toDTOs(List<Rol> list) {
        return list.stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<Rol> toEntityList(List<RolDTO> list) {
        return list.stream().map(this::toEntity).collect(Collectors.toList());
    }
}