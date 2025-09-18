package husj.referencia.service.impl;

import husj.referencia.model.dto.HospitalDTO;
import husj.referencia.model.entity.Hospital;
import husj.referencia.repository.HospitalRepository;
import husj.referencia.service.HospitalService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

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
    public Page<HospitalDTO> ListarHospital(int page, int size) {
        Pageable pageable = PageRequest.of(page,size);
        return hospitalRepository.findAll(pageable)
                .map(hospital->modelMapper.map(hospital, HospitalDTO.class));
    }

    @Override
    public Optional<HospitalDTO> buscarPorId(Long id) {
        return hospitalRepository.findById(id)
                .map(hospital -> modelMapper.map(hospital,HospitalDTO.class));
    }

    @Override
    public HospitalDTO guardar(HospitalDTO dto) {
        Hospital entidad = modelMapper.map(dto, Hospital.class);

        Hospital guardado = hospitalRepository.save(entidad);
        return modelMapper.map(guardado, HospitalDTO.class);
    }

    @Override
    public void eliminar(Long id) {
        hospitalRepository.deleteById(id);
    }
}
