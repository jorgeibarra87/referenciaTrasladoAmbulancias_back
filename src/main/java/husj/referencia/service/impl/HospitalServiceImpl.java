package husj.referencia.service.impl;

import husj.referencia.model.dto.request.HospitalReqDTO;
import husj.referencia.model.entity.Hospital;
import husj.referencia.repository.HospitalRepository;
import husj.referencia.service.HospitalService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HospitalServiceImpl implements HospitalService {

    private final HospitalRepository hospitalRepository;
    private final ModelMapper modelMapper;
    @Autowired
    public HospitalServiceImpl(HospitalRepository hospitalRepository, ModelMapper modelMapper){
        this.hospitalRepository= hospitalRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<HospitalReqDTO> ListarHospital() {
        return hospitalRepository.findAll()
                .stream().map(hospital-> modelMapper.map(hospital, HospitalReqDTO.class))
                .toList();
    }

    @Override
    public Optional<HospitalReqDTO> buscarPorId(Long id) {
        return hospitalRepository.findById(id)
                .map(hospital -> modelMapper.map(hospital, HospitalReqDTO.class));
    }

    @Override
    public HospitalReqDTO guardar(HospitalReqDTO dto) {
        Hospital entidad = modelMapper.map(dto, Hospital.class);

        Hospital guardado = hospitalRepository.save(entidad);
        return modelMapper.map(guardado, HospitalReqDTO.class);
    }

}
