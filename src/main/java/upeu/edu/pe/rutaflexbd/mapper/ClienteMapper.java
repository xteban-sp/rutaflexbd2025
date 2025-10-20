package upeu.edu.pe.rutaflexbd.mapper;

import org.springframework.stereotype.Component;
import upeu.edu.pe.rutaflexbd.dto.ClienteDTO;
import upeu.edu.pe.rutaflexbd.entity.Cliente;
import upeu.edu.pe.rutaflexbd.mapper.base.BaseMappers;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ClienteMapper implements BaseMappers<Cliente, ClienteDTO> {

    @Override
    public ClienteDTO toDTO(Cliente entity) {
        if (entity == null) return null;
        ClienteDTO dto = new ClienteDTO();
        dto.setIdCliente(entity.getIdCliente());
        dto.setRuc(entity.getRuc());
        dto.setRazonSocial(entity.getRazonSocial());
        return dto;
    }

    @Override
    public Cliente toEntity(ClienteDTO dto) {
        if (dto == null) return null;
        Cliente entity = new Cliente();
        entity.setIdCliente(dto.getIdCliente());
        entity.setRuc(dto.getRuc());
        entity.setRazonSocial(dto.getRazonSocial());
        return entity;
    }

    @Override
    public List<ClienteDTO> toDTOs(List<Cliente> list) {
        return list.stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<Cliente> toEntityList(List<ClienteDTO> list) {
        return list.stream().map(this::toEntity).collect(Collectors.toList());
    }
}