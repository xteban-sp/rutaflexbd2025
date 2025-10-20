package upeu.edu.pe.rutaflexbd.mapper;

import org.springframework.stereotype.Component;
import upeu.edu.pe.rutaflexbd.dto.ChoferDTO;
import upeu.edu.pe.rutaflexbd.entity.Chofer;
import upeu.edu.pe.rutaflexbd.mapper.base.BaseMappers;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ChoferMapper implements BaseMappers<Chofer, ChoferDTO> {

    @Override
    public ChoferDTO toDTO(Chofer entity) {
        if (entity == null) return null;
        ChoferDTO dto = new ChoferDTO();
        dto.setIdChofer(entity.getIdChofer());
        dto.setNombres(entity.getNombres());
        dto.setApellidos(entity.getApellidos());
        dto.setDni(entity.getDni());
        dto.setLicencia(entity.getLicencia());
        dto.setTelefono(entity.getTelefono());
        return dto;
    }

    @Override
    public Chofer toEntity(ChoferDTO dto) {
        if (dto == null) return null;
        Chofer entity = new Chofer();
        entity.setIdChofer(dto.getIdChofer());
        entity.setNombres(dto.getNombres());
        entity.setApellidos(dto.getApellidos());
        entity.setDni(dto.getDni());
        entity.setLicencia(dto.getLicencia());
        entity.setTelefono(dto.getTelefono());
        return entity;
    }

    @Override
    public List<ChoferDTO> toDTOs(List<Chofer> list) {
        return list.stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<Chofer> toEntityList(List<ChoferDTO> list) {
        return list.stream().map(this::toEntity).collect(Collectors.toList());
    }
}