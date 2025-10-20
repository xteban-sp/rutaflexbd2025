package upeu.edu.pe.rutaflexbd.mapper;

import org.springframework.stereotype.Component;
import upeu.edu.pe.rutaflexbd.dto.TipoSoatDTO;
import upeu.edu.pe.rutaflexbd.entity.TipoSoat;
import upeu.edu.pe.rutaflexbd.mapper.base.BaseMappers;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class TipoSoatMapper implements BaseMappers<TipoSoat, TipoSoatDTO> {

    @Override
    public TipoSoatDTO toDTO(TipoSoat entity) {
        if (entity == null) return null;
        TipoSoatDTO dto = new TipoSoatDTO();
        dto.setIdTipoSoat(entity.getIdTipoSoat());
        dto.setDescripcion(entity.getDescripcion());
        return dto;
    }

    @Override
    public TipoSoat toEntity(TipoSoatDTO dto) {
        if (dto == null) return null;
        TipoSoat entity = new TipoSoat();
        entity.setIdTipoSoat(dto.getIdTipoSoat());
        entity.setDescripcion(dto.getDescripcion());
        return entity;
    }

    @Override
    public List<TipoSoatDTO> toDTOs(List<TipoSoat> list) {
        return list.stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<TipoSoat> toEntityList(List<TipoSoatDTO> list) {
        return list.stream().map(this::toEntity).collect(Collectors.toList());
    }
}