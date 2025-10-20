package upeu.edu.pe.rutaflexbd.mapper;

import org.springframework.stereotype.Component;
import upeu.edu.pe.rutaflexbd.dto.TipoDocDTO;
import upeu.edu.pe.rutaflexbd.entity.TipoDoc;
import upeu.edu.pe.rutaflexbd.mapper.base.BaseMappers;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class TipoDocMapper implements BaseMappers<TipoDoc, TipoDocDTO> {

    @Override
    public TipoDocDTO toDTO(TipoDoc entity) {
        if (entity == null) return null;
        TipoDocDTO dto = new TipoDocDTO();
        dto.setIdTipoDoc(entity.getIdTipoDoc());
        dto.setDescripcion(entity.getDescripcion());
        return dto;
    }

    @Override
    public TipoDoc toEntity(TipoDocDTO dto) {
        if (dto == null) return null;
        TipoDoc entity = new TipoDoc();
        entity.setIdTipoDoc(dto.getIdTipoDoc());
        entity.setDescripcion(dto.getDescripcion());
        return entity;
    }

    @Override
    public List<TipoDocDTO> toDTOs(List<TipoDoc> list) {
        return list.stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<TipoDoc> toEntityList(List<TipoDocDTO> list) {
        return list.stream().map(this::toEntity).collect(Collectors.toList());
    }
}