package husj.referencia.service;

import husj.referencia.model.dto.HospitalDTO;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface HospitalService {

    List<HospitalDTO> ListarHospital();
    Optional<HospitalDTO> buscarPorId(Long id);
    HospitalDTO guardar(HospitalDTO hospital);

}
