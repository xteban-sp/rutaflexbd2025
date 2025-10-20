package upeu.edu.pe.rutaflexbd.mapper;

import org.springframework.stereotype.Component;
import upeu.edu.pe.rutaflexbd.dto.TipoUrgenciaDTO;
import upeu.edu.pe.rutaflexbd.entity.TipoUrgencia;
import upeu.edu.pe.rutaflexbd.mapper.base.BaseMappers;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class TipoUrgenciaMapper implements BaseMappers<TipoUrgencia, TipoUrgenciaDTO> {

    @Override
    public TipoUrgenciaDTO toDTO(TipoUrgencia entity) {
        if (entity == null) return null;
        TipoUrgenciaDTO dto = new TipoUrgenciaDTO();
        dto.setIdTipoUrgencia(entity.getIdTipoUrgencia());
        dto.setDescripcion(entity.getDescripcion());
        return dto;
    }

    @Override
    public TipoUrgencia toEntity(TipoUrgenciaDTO dto) {
        if (dto == null) return null;
        TipoUrgencia entity = new TipoUrgencia();
        entity.setIdTipoUrgencia(dto.getIdTipoUrgencia());
        entity.setDescripcion(dto.getDescripcion());
        return entity;
    }

    @Override
    public List<TipoUrgenciaDTO> toDTOs(List<TipoUrgencia> list) {
        return list.stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<TipoUrgencia> toEntityList(List<TipoUrgenciaDTO> list) {
        return list.stream().map(this::toEntity).collect(Collectors.toList());
    }
}