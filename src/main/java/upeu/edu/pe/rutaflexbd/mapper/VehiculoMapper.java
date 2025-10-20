package upeu.edu.pe.rutaflexbd.mapper;

import org.springframework.stereotype.Component;
import upeu.edu.pe.rutaflexbd.dto.VehiculoDTO;
import upeu.edu.pe.rutaflexbd.entity.Vehiculo;
import upeu.edu.pe.rutaflexbd.mapper.base.BaseMappers;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class VehiculoMapper implements BaseMappers<Vehiculo, VehiculoDTO> {

    @Override
    public VehiculoDTO toDTO(Vehiculo entity) {
        if (entity == null) return null;
        VehiculoDTO dto = new VehiculoDTO();
        dto.setIdVehiculo(entity.getIdVehiculo());
        dto.setPlaca(entity.getPlaca());
        dto.setMarca(entity.getMarca());
        dto.setModelo(entity.getModelo());
        dto.setCapacidad(entity.getCapacidad());
        return dto;
    }

    @Override
    public Vehiculo toEntity(VehiculoDTO dto) {
        if (dto == null) return null;
        Vehiculo entity = new Vehiculo();
        entity.setIdVehiculo(dto.getIdVehiculo());
        entity.setPlaca(dto.getPlaca());
        entity.setMarca(dto.getMarca());
        entity.setModelo(dto.getModelo());
        entity.setCapacidad(dto.getCapacidad());
        return entity;
    }

    @Override
    public List<VehiculoDTO> toDTOs(List<Vehiculo> list) {
        return list.stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<Vehiculo> toEntityList(List<VehiculoDTO> list) {
        return list.stream().map(this::toEntity).collect(Collectors.toList());
    }
}