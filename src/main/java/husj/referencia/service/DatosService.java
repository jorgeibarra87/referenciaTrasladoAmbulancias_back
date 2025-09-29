package husj.referencia.service;

import husj.referencia.model.dto.request.DatosReqDTO;
import husj.referencia.model.dto.response.DatosResDTO;
import org.springframework.data.domain.Page;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface DatosService {

    Page<DatosResDTO> listarDatos(int page, int size);
    List<DatosReqDTO> listarDatosPorRangoFecha(LocalDateTime fechaInicio, LocalDateTime fechaFin);
    Optional<DatosReqDTO> buscarPorId(Long id);
    List<DatosReqDTO> buscarPorDocumento(String documento);
    DatosReqDTO guardar(DatosReqDTO datos);
}
