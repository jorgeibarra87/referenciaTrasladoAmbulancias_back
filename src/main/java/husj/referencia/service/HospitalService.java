package husj.referencia.service;

import husj.referencia.model.dto.HospitalDTO;
import org.springframework.data.domain.Page;

import java.util.Optional;

public interface HospitalService {
    Page<HospitalDTO> ListarHospital(int page, int size);

    Optional<HospitalDTO> buscarPorId(Long id);

    HospitalDTO guardar(HospitalDTO hospital);

    void eliminar(Long id);
}
