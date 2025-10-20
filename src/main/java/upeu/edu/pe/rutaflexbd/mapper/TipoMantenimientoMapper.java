package upeu.edu.pe.rutaflexbd.mapper;

import org.springframework.stereotype.Component;
import upeu.edu.pe.rutaflexbd.dto.TipoMantenimientoDTO;
import upeu.edu.pe.rutaflexbd.entity.TipoMantenimiento;
import upeu.edu.pe.rutaflexbd.mapper.base.BaseMappers;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class TipoMantenimientoMapper implements BaseMappers<TipoMantenimiento, TipoMantenimientoDTO> {

    @Override
    public TipoMantenimientoDTO toDTO(TipoMantenimiento entity) {
        if (entity == null) return null;
        TipoMantenimientoDTO dto = new TipoMantenimientoDTO();
        dto.setIdTipoMantenimiento(entity.getIdTipoMantenimiento());
        dto.setDescripcion(entity.getDescripcion());
        return dto;
    }

    @Override
    public TipoMantenimiento toEntity(TipoMantenimientoDTO dto) {
        if (dto == null) return null;
        TipoMantenimiento entity = new TipoMantenimiento();
        entity.setIdTipoMantenimiento(dto.getIdTipoMantenimiento());
        entity.setDescripcion(dto.getDescripcion());
        return entity;
    }

    @Override
    public List<TipoMantenimientoDTO> toDTOs(List<TipoMantenimiento> list) {
        return list.stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<TipoMantenimiento> toEntityList(List<TipoMantenimientoDTO> list) {
        return list.stream().map(this::toEntity).collect(Collectors.toList());
    }
}