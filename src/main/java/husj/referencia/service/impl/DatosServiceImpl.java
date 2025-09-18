package husj.referencia.service.impl;

import husj.referencia.model.dto.DatosDTO;
import husj.referencia.model.entity.Datos;
import husj.referencia.repository.DatosRepository;
import husj.referencia.repository.HospitalRepository;
import husj.referencia.service.DatosService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DatosServiceImpl implements DatosService {
    private final DatosRepository datosRepository;
    private final HospitalRepository hospitalRepository;
    private final ModelMapper modelMapper;

    @Autowired
    public DatosServiceImpl(DatosRepository datosRepository,
                            HospitalRepository hospitalRepository,
                            ModelMapper modelMapper) {
        this.datosRepository = datosRepository;
        this.hospitalRepository = hospitalRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public Page<DatosDTO> listarDatos(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return datosRepository.findAll(pageable)
                .map(datos -> modelMapper.map(datos, DatosDTO.class));
    }

    @Override
    public Optional<DatosDTO> buscarPorId(Long id) {
        return datosRepository.findById(id)
                .map(datos -> modelMapper.map(datos, DatosDTO.class));
    }

    @Override
    public DatosDTO guardar(DatosDTO dto) {
        Datos entidad = modelMapper.map(dto, Datos.class);

        // setear relaciones
        if (dto.getIdHospital() != null) {
            entidad.setHospital(
                    hospitalRepository.findById(dto.getIdHospital()).orElse(null)
            );
        }

        Datos guardado = datosRepository.save(entidad);
        return modelMapper.map(guardado, DatosDTO.class);
    }

    @Override
    public void eliminar(Long id) {
        datosRepository.deleteById(id);
    }
}
