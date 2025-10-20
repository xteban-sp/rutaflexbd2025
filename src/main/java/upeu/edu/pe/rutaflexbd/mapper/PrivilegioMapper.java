package upeu.edu.pe.rutaflexbd.mapper;

import org.springframework.stereotype.Component;
import upeu.edu.pe.rutaflexbd.dto.PrivilegioDTO;
import upeu.edu.pe.rutaflexbd.entity.Privilegio;
import upeu.edu.pe.rutaflexbd.mapper.base.BaseMappers;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PrivilegioMapper implements BaseMappers<Privilegio, PrivilegioDTO> {

    @Override
    public PrivilegioDTO toDTO(Privilegio entity) {
        if (entity == null) return null;
        PrivilegioDTO dto = new PrivilegioDTO();
        dto.setIdPrivilegio(entity.getIdPrivilegio());
        dto.setDescripcion(entity.getDescripcion());
        return dto;
    }

    @Override
    public Privilegio toEntity(PrivilegioDTO dto) {
        if (dto == null) return null;
        Privilegio entity = new Privilegio();
        entity.setIdPrivilegio(dto.getIdPrivilegio());
        entity.setDescripcion(dto.getDescripcion());
        return entity;
    }

    @Override
    public List<PrivilegioDTO> toDTOs(List<Privilegio> list) {
        return list.stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<Privilegio> toEntityList(List<PrivilegioDTO> list) {
        return list.stream().map(this::toEntity).collect(Collectors.toList());
    }
}