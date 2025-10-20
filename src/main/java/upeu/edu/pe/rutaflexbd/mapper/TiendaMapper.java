package upeu.edu.pe.rutaflexbd.mapper;

import org.springframework.stereotype.Component;
import upeu.edu.pe.rutaflexbd.dto.TiendaDTO;
import upeu.edu.pe.rutaflexbd.entity.Tienda;
import upeu.edu.pe.rutaflexbd.mapper.base.BaseMappers;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class TiendaMapper implements BaseMappers<Tienda, TiendaDTO> {

    @Override
    public TiendaDTO toDTO(Tienda entity) {
        if (entity == null) return null;
        TiendaDTO dto = new TiendaDTO();
        dto.setIdTienda(entity.getIdTienda());
        dto.setDireccion(entity.getDireccion());
        dto.setNombre(entity.getNombre());
        dto.setDistrito(entity.getDistrito());
        return dto;
    }

    @Override
    public Tienda toEntity(TiendaDTO dto) {
        if (dto == null) return null;
        Tienda entity = new Tienda();
        entity.setIdTienda(dto.getIdTienda());
        entity.setDireccion(dto.getDireccion());
        entity.setNombre(dto.getNombre());
        entity.setDistrito(dto.getDistrito());
        return entity;
    }

    @Override
    public List<TiendaDTO> toDTOs(List<Tienda> list) {
        return list.stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<Tienda> toEntityList(List<TiendaDTO> list) {
        return list.stream().map(this::toEntity).collect(Collectors.toList());
    }
}