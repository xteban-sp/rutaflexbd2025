package upeu.edu.pe.rutaflexbd.mapper;

import org.springframework.stereotype.Component;
import upeu.edu.pe.rutaflexbd.dto.DocServicioDTO;
import upeu.edu.pe.rutaflexbd.entity.DocServicio;
import upeu.edu.pe.rutaflexbd.mapper.base.BaseMappers;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class DocServicioMapper implements BaseMappers<DocServicio, DocServicioDTO> {

    @Override
    public DocServicioDTO toDTO(DocServicio entity) {
        if (entity == null) return null;
        DocServicioDTO dto = new DocServicioDTO();
        dto.setIdDocServicio(entity.getIdDocServicio());
        dto.setIdServicio(entity.getServicio() != null ? entity.getServicio().getIdServicio() : null);
        dto.setTipoDocDescripcion(entity.getTipoDoc() != null ? entity.getTipoDoc().getDescripcion() : null);
        dto.setCodigo(entity.getCodigo());
        return dto;
    }

    @Override
    public DocServicio toEntity(DocServicioDTO dto) {
        if (dto == null) return null;
        DocServicio entity = new DocServicio();
        entity.setIdDocServicio(dto.getIdDocServicio());
        entity.setCodigo(dto.getCodigo());
        // Relaciones se asignan en servicio
        return entity;
    }

    @Override
    public List<DocServicioDTO> toDTOs(List<DocServicio> list) {
        return list.stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<DocServicio> toEntityList(List<DocServicioDTO> list) {
        return list.stream().map(this::toEntity).collect(Collectors.toList());
    }
}