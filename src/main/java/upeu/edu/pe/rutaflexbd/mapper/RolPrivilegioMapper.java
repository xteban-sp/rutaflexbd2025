package upeu.edu.pe.rutaflexbd.mapper;

import org.springframework.stereotype.Component;
import upeu.edu.pe.rutaflexbd.dto.RolPrivilegioDTO;
import upeu.edu.pe.rutaflexbd.entity.RolPrivilegio;
import upeu.edu.pe.rutaflexbd.mapper.base.BaseMappers;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class RolPrivilegioMapper implements BaseMappers<RolPrivilegio, RolPrivilegioDTO> {

    @Override
    public RolPrivilegioDTO toDTO(RolPrivilegio entity) {
        if (entity == null) return null;
        RolPrivilegioDTO dto = new RolPrivilegioDTO();
        dto.setIdRolPrivilegio(entity.getIdRolPrivilegio());
        dto.setIdRol(entity.getRol() != null ? entity.getRol().getIdRol() : null);
        dto.setIdPrivilegio(entity.getPrivilegio() != null ? entity.getPrivilegio().getIdPrivilegio() : null);
        return dto;
    }

    @Override
    public RolPrivilegio toEntity(RolPrivilegioDTO dto) {
        if (dto == null) return null;
        RolPrivilegio entity = new RolPrivilegio();
        entity.setIdRolPrivilegio(dto.getIdRolPrivilegio());
        // Relaciones se asignan en servicio
        return entity;
    }

    @Override
    public List<RolPrivilegioDTO> toDTOs(List<RolPrivilegio> list) {
        return list.stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<RolPrivilegio> toEntityList(List<RolPrivilegioDTO> list) {
        return list.stream().map(this::toEntity).collect(Collectors.toList());
    }
}