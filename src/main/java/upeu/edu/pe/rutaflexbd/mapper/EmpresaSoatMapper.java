package upeu.edu.pe.rutaflexbd.mapper;

import org.springframework.stereotype.Component;
import upeu.edu.pe.rutaflexbd.dto.EmpresaSoatDTO;
import upeu.edu.pe.rutaflexbd.entity.EmpresaSoat;
import upeu.edu.pe.rutaflexbd.mapper.base.BaseMappers;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class EmpresaSoatMapper implements BaseMappers<EmpresaSoat, EmpresaSoatDTO> {

    @Override
    public EmpresaSoatDTO toDTO(EmpresaSoat entity) {
        if (entity == null) return null;
        EmpresaSoatDTO dto = new EmpresaSoatDTO();
        dto.setIdEmpresaSoat(entity.getIdEmpresaSoat());
        dto.setNombre(entity.getNombre());
        dto.setRuc(entity.getRuc());
        return dto;
    }

    @Override
    public EmpresaSoat toEntity(EmpresaSoatDTO dto) {
        if (dto == null) return null;
        EmpresaSoat entity = new EmpresaSoat();
        entity.setIdEmpresaSoat(dto.getIdEmpresaSoat());
        entity.setNombre(dto.getNombre());
        entity.setRuc(dto.getRuc());
        return entity;
    }

    @Override
    public List<EmpresaSoatDTO> toDTOs(List<EmpresaSoat> list) {
        return list.stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<EmpresaSoat> toEntityList(List<EmpresaSoatDTO> list) {
        return list.stream().map(this::toEntity).collect(Collectors.toList());
    }
}