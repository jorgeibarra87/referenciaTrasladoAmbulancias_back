package husj.referencia.service.impl;

import husj.referencia.model.dto.DatosDTO;
import husj.referencia.model.entity.Datos;
import husj.referencia.model.entity.Ingreso;
import husj.referencia.repository.DatosRepository;
import husj.referencia.repository.HospitalRepository;
import husj.referencia.service.DatosService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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
    @Transactional(readOnly = true)
    public Page<DatosDTO> listarDatos(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return datosRepository.findAll(pageable)
                .map(datos -> modelMapper.map(datos, DatosDTO.class));
    }

//    @Override
//    public Page<DatosDTO> listarDatosPorRangoFechaPaginado(LocalDate fechaInicio, LocalDate fechaFin, int page, int size) {
//        Pageable pageable = PageRequest.of(page, size);
//        return datosRepository.findByFechaBetween(fechaInicio, fechaFin, pageable)
//                .map(datos -> modelMapper.map(datos, DatosDTO.class));
//    }

    @Override
    @Transactional(readOnly = true)
    public List<DatosDTO> listarDatosPorRangoFecha(LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        List<Datos> datos = datosRepository.findByFechaBetween(fechaInicio, fechaFin);
        return datos.stream()
                .map(dato -> modelMapper.map(dato, DatosDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<DatosDTO> buscarPorId(Long id) {
        return datosRepository.findById(id)
                .map(datos -> modelMapper.map(datos, DatosDTO.class));
    }

    //método para buscar por documento
    @Override
    public List<DatosDTO> buscarPorDocumento(String documento) {
        List<Datos> datos = datosRepository.findByIdentificacion(documento);
        return datos.stream()
                .map(dato -> modelMapper.map(dato, DatosDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public DatosDTO guardar(DatosDTO dto) {
        Datos entidad = modelMapper.map(dto, Datos.class);
        // setear relaciones
        if (dto.getHospital_id() != null) {
            entidad.setHospital(
                    hospitalRepository.findById(dto.getHospital_id()).orElseThrow(() -> new RuntimeException("Hospital no encontrado"))
            );
        }
        if(entidad.getIngresos() != null){
            for(Ingreso ingreso : entidad.getIngresos()){
                ingreso.setDatos(entidad);
            }
        }

        Datos guardado = datosRepository.save(entidad);
        return modelMapper.map(guardado, DatosDTO.class);
    }

}
