package husj.referencia.service;

import husj.referencia.model.dto.DatosDTO;
import org.springframework.data.domain.Page;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface DatosService {

    Page<DatosDTO> listarDatos(int page, int size);
    List<DatosDTO> listarDatosPorRangoFecha(LocalDateTime fechaInicio, LocalDateTime fechaFin);
    Optional<DatosDTO> buscarPorId(Long id);
    List<DatosDTO> buscarPorDocumento(String documento);
    DatosDTO guardar(DatosDTO datos);
}
