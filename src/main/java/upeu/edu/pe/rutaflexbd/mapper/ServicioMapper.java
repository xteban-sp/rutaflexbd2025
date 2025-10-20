package upeu.edu.pe.rutaflexbd.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import upeu.edu.pe.rutaflexbd.dto.*;
import upeu.edu.pe.rutaflexbd.entity.Servicio;
import upeu.edu.pe.rutaflexbd.mapper.base.BaseMappers;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ServicioMapper implements BaseMappers<Servicio, ServicioDTO> {

    @Autowired
    private VehiculoMapper vehiculoMapper;

    @Autowired
    private ChoferMapper choferMapper;

    @Autowired
    private ClienteMapper clienteMapper;

    @Autowired
    private UsuarioMapper usuarioMapper;

    @Autowired
    private EstadoMapper estadoMapper;

    @Override
    public ServicioDTO toDTO(Servicio entity) {
        if (entity == null) return null;
        ServicioDTO dto = new ServicioDTO();
        dto.setIdServicio(entity.getIdServicio());
        dto.setVehiculo(vehiculoMapper.toDTO(entity.getVehiculo()));
        dto.setChofer(choferMapper.toDTO(entity.getChofer()));
        dto.setCliente(clienteMapper.toDTO(entity.getCliente()));
        dto.setUsuario(usuarioMapper.toDTO(entity.getUsuario()));
        dto.setEstado(estadoMapper.toDTO(entity.getEstado()));
        dto.setEstadoCodigo(entity.getEstadoCodigo());
        dto.setObservacion(entity.getObservacion());
        dto.setFecha(entity.getFecha());
        return dto;
    }

    @Override
    public Servicio toEntity(ServicioDTO dto) {
        if (dto == null) return null;
        Servicio entity = new Servicio();
        entity.setIdServicio(dto.getIdServicio());
        entity.setEstadoCodigo(dto.getEstadoCodigo());
        entity.setObservacion(dto.getObservacion());
        entity.setFecha(dto.getFecha());
        // Las relaciones se asignan en el servicio usando repositorios
        return entity;
    }

    @Override
    public List<ServicioDTO> toDTOs(List<Servicio> list) {
        return list.stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<Servicio> toEntityList(List<ServicioDTO> list) {
        return list.stream().map(this::toEntity).collect(Collectors.toList());
    }
}