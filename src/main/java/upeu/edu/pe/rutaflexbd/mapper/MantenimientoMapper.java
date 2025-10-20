package upeu.edu.pe.rutaflexbd.mapper;

import org.springframework.stereotype.Component;
import upeu.edu.pe.rutaflexbd.dto.MantenimientoDTO;
import upeu.edu.pe.rutaflexbd.entity.Mantenimiento;
import upeu.edu.pe.rutaflexbd.mapper.base.BaseMappers;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class MantenimientoMapper implements BaseMappers<Mantenimiento, MantenimientoDTO> {

    @Override
    public MantenimientoDTO toDTO(Mantenimiento entity) {
        if (entity == null) return null;
        MantenimientoDTO dto = new MantenimientoDTO();
        dto.setIdMantenimiento(entity.getIdMantenimiento());
        dto.setIdVehiculo(entity.getVehiculo() != null ? entity.getVehiculo().getIdVehiculo() : null);
        dto.setTipoMantenimientoDescripcion(entity.getTipoMantenimiento() != null ? entity.getTipoMantenimiento().getDescripcion() : null);
        dto.setTipoUrgenciaDescripcion(entity.getTipoUrgencia() != null ? entity.getTipoUrgencia().getDescripcion() : null);
        dto.setFecha(entity.getFecha());
        dto.setDiagnostico(entity.getDiagnostico());
        return dto;
    }

    @Override
    public Mantenimiento toEntity(MantenimientoDTO dto) {
        if (dto == null) return null;
        Mantenimiento entity = new Mantenimiento();
        entity.setIdMantenimiento(dto.getIdMantenimiento());
        entity.setFecha(dto.getFecha());
        entity.setDiagnostico(dto.getDiagnostico());
        // Relaciones se asignan en servicio
        return entity;
    }

    @Override
    public List<MantenimientoDTO> toDTOs(List<Mantenimiento> list) {
        return list.stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<Mantenimiento> toEntityList(List<MantenimientoDTO> list) {
        return list.stream().map(this::toEntity).collect(Collectors.toList());
    }
}