package husj.referencia.service;

import husj.referencia.model.dto.request.HospitalReqDTO;

import java.util.List;
import java.util.Optional;

public interface HospitalService {

    List<HospitalReqDTO> ListarHospital();
    Optional<HospitalReqDTO> buscarPorId(Long id);
    HospitalReqDTO guardar(HospitalReqDTO hospital);

}
