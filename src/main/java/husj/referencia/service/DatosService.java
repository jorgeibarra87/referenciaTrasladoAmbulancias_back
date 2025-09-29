package husj.referencia.service;

import husj.referencia.model.dto.request.DatosReqDTO;
import husj.referencia.model.dto.response.DatosResDTO;
import org.springframework.data.domain.Page;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface DatosService {

    Page<DatosResDTO> listarDatos(int page, int size);
    List<DatosResDTO> listarDatosPorRangoFecha(LocalDateTime fechaInicio, LocalDateTime fechaFin);
    Optional<DatosResDTO> buscarPorId(Long id);
    List<DatosResDTO> buscarPorDocumento(String documento);
    DatosReqDTO guardar(DatosReqDTO datos);
}
