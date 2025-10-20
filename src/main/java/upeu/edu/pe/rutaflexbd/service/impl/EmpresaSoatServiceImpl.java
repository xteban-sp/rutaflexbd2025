package upeu.edu.pe.rutaflexbd.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import upeu.edu.pe.rutaflexbd.entity.EmpresaSoat;
import upeu.edu.pe.rutaflexbd.repository.EmpresaSoatRepository;
import upeu.edu.pe.rutaflexbd.mapper.EmpresaSoatMapper;
import upeu.edu.pe.rutaflexbd.service.service.EmpresaSoatService;
import upeu.edu.pe.rutaflexbd.service.base.GenericService;
import upeu.edu.pe.rutaflexbd.dto.EmpresaSoatDTO;
import org.hibernate.service.spi.ServiceException;

import java.util.List;
import java.util.Optional;

@Service
public class EmpresaSoatServiceImpl implements EmpresaSoatService {

    @Autowired
    private EmpresaSoatRepository repository;

    @Autowired
    private EmpresaSoatMapper mapper;

    @Override
    public EmpresaSoatDTO create(EmpresaSoatDTO dto) throws ServiceException {
        try {
            EmpresaSoat entity = mapper.toEntity(dto);
            EmpresaSoat saved = repository.save(entity);
            return mapper.toDTO(saved);
        } catch (Exception e) {
            throw new ServiceException("Error al crear EmpresaSoat", e);
        }
    }

    @Override
    public EmpresaSoatDTO update(Long id, EmpresaSoatDTO dto) throws ServiceException {
        try {
            Optional<EmpresaSoat> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("EmpresaSoat no encontrada con ID: " + id);
            }
            EmpresaSoat entity = optional.get();
            // Actualizamos solo campos modificables
            entity.setNombre(dto.getNombre());
            entity.setRuc(dto.getRuc());
            EmpresaSoat updated = repository.save(entity);
            return mapper.toDTO(updated);
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar EmpresaSoat", e);
        }
    }

    @Override
    public EmpresaSoatDTO findById(Long id) throws ServiceException {
        try {
            Optional<EmpresaSoat> optional = repository.findById(id);
            if (optional.isEmpty()) {
                throw new ServiceException("EmpresaSoat no encontrada con ID: " + id);
            }
            return mapper.toDTO(optional.get());
        } catch (Exception e) {
            throw new ServiceException("Error al buscar EmpresaSoat por ID", e);
        }
    }

    @Override
    public void deleteById(Long id) throws ServiceException {
        try {
            if (!repository.existsById(id)) {
                throw new ServiceException("EmpresaSoat no encontrada con ID: " + id);
            }
            repository.deleteById(id);
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar EmpresaSoat", e);
        }
    }

    @Override
    public List<EmpresaSoatDTO> findAll() throws ServiceException {
        try {
            List<EmpresaSoat> entities = repository.findAll();
            return mapper.toDTOs(entities);
        } catch (Exception e) {
            throw new ServiceException("Error al listar EmpresaSoats", e);
        }
    }
}