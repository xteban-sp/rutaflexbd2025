package upeu.edu.pe.rutaflexbd.mapper;

import org.springframework.stereotype.Component;
import upeu.edu.pe.rutaflexbd.dto.EstadoDTO;
import upeu.edu.pe.rutaflexbd.entity.Estado;
import upeu.edu.pe.rutaflexbd.mapper.base.BaseMappers;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class EstadoMapper implements BaseMappers<Estado, EstadoDTO> {

    @Override
    public EstadoDTO toDTO(Estado entity) {
        if (entity == null) return null;
        EstadoDTO dto = new EstadoDTO();
        dto.setIdEstado(entity.getIdEstado());
        dto.setDescripcion(entity.getDescripcion());
        dto.setTipo(entity.getTipo());
        return dto;
    }

    @Override
    public Estado toEntity(EstadoDTO dto) {
        if (dto == null) return null;
        Estado entity = new Estado();
        entity.setIdEstado(dto.getIdEstado());
        entity.setDescripcion(dto.getDescripcion());
        entity.setTipo(dto.getTipo());
        return entity;
    }

    @Override
    public List<EstadoDTO> toDTOs(List<Estado> list) {
        return list.stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<Estado> toEntityList(List<EstadoDTO> list) {
        return list.stream().map(this::toEntity).collect(Collectors.toList());
    }
}