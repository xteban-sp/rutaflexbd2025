package upeu.edu.pe.rutaflexbd.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import upeu.edu.pe.rutaflexbd.dto.DetalleDTO;
import upeu.edu.pe.rutaflexbd.dto.EstadoDTO;
import upeu.edu.pe.rutaflexbd.dto.TiendaDTO;
import upeu.edu.pe.rutaflexbd.entity.Detalle;
import upeu.edu.pe.rutaflexbd.mapper.base.BaseMappers;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class DetalleMapper implements BaseMappers<Detalle, DetalleDTO> {

    @Autowired
    private TiendaMapper tiendaMapper;

    @Autowired
    private EstadoMapper estadoMapper;
    @Autowired
    private ServicioMapper servicioMapper;

    @Override
    public DetalleDTO toDTO(Detalle entity) {
        if (entity == null) return null;
        DetalleDTO dto = new DetalleDTO();
        dto.setIdDetalle(entity.getIdDetalle());
        dto.setCodEntrega(entity.getCodEntrega());
        dto.setPeso(entity.getPeso());
        dto.setRuta(entity.getRuta());
        dto.setVolumenM3(entity.getVolumenM3());
        dto.setAlmacen(entity.getAlmacen());
        dto.setVhInicio(entity.getVhInicio());
        dto.setVhFinal(entity.getVhFinal());
        dto.setObservacionCliente(entity.getObservacionCliente());
        dto.setServicio(servicioMapper.toDTO(entity.getServicio()));
        dto.setTienda(tiendaMapper.toDTO(entity.getTienda()));
        dto.setEstado(estadoMapper.toDTO(entity.getEstado()));
        return dto;
    }

    @Override
    public Detalle toEntity(DetalleDTO dto) {
        if (dto == null) return null;
        Detalle entity = new Detalle();
        entity.setIdDetalle(dto.getIdDetalle());
        entity.setCodEntrega(dto.getCodEntrega());
        entity.setPeso(dto.getPeso());
        entity.setRuta(dto.getRuta());
        entity.setVolumenM3(dto.getVolumenM3());
        entity.setAlmacen(dto.getAlmacen());
        entity.setVhInicio(dto.getVhInicio());
        entity.setVhFinal(dto.getVhFinal());
        entity.setObservacionCliente(dto.getObservacionCliente());
        // Relaciones se asignan en servicio
        return entity;
    }

    @Override
    public List<DetalleDTO> toDTOs(List<Detalle> list) {
        return list.stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<Detalle> toEntityList(List<DetalleDTO> list) {
        return list.stream().map(this::toEntity).collect(Collectors.toList());
    }
}