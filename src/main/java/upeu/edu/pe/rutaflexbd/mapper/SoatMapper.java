package upeu.edu.pe.rutaflexbd.mapper;

import org.springframework.stereotype.Component;
import upeu.edu.pe.rutaflexbd.dto.SoatDTO;
import upeu.edu.pe.rutaflexbd.entity.Soat;
import upeu.edu.pe.rutaflexbd.mapper.base.BaseMappers;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class SoatMapper implements BaseMappers<Soat, SoatDTO> {

    @Override
    public SoatDTO toDTO(Soat entity) {
        if (entity == null) return null;
        SoatDTO dto = new SoatDTO();
        dto.setIdSoat(entity.getIdSoat());
        dto.setIdEmpresaSoat(entity.getEmpresaSoat() != null ? entity.getEmpresaSoat().getIdEmpresaSoat() : null);
        dto.setIdVehiculo(entity.getVehiculo() != null ? entity.getVehiculo().getIdVehiculo() : null);
        dto.setIdTipoSoat(entity.getTipoSoat() != null ? entity.getTipoSoat().getIdTipoSoat() : null);
        dto.setNroPoliza(entity.getNroPoliza());
        dto.setFechaInicio(entity.getFechaInicio());
        dto.setFechaFin(entity.getFechaFin());
        return dto;
    }

    @Override
    public Soat toEntity(SoatDTO dto) {
        if (dto == null) return null;
        Soat entity = new Soat();
        entity.setIdSoat(dto.getIdSoat());
        entity.setNroPoliza(dto.getNroPoliza());
        entity.setFechaInicio(dto.getFechaInicio());
        entity.setFechaFin(dto.getFechaFin());
        // Las relaciones se asignan en el servicio usando repositorios
        return entity;
    }

    @Override
    public List<SoatDTO> toDTOs(List<Soat> list) {
        return list.stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<Soat> toEntityList(List<SoatDTO> list) {
        return list.stream().map(this::toEntity).collect(Collectors.toList());
    }
}