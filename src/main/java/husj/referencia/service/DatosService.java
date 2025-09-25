package husj.referencia.service;

import husj.referencia.model.dto.DatosDTO;
import org.springframework.data.domain.Page;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface DatosService {
    Page<DatosDTO> listarDatos(int page, int size);
    //Page<DatosDTO> listarDatosPorRangoFechaPaginado(LocalDate fechaInicio, LocalDate fechaFin, int page, int size);
    List<DatosDTO> listarDatosPorRangoFecha(LocalDateTime fechaInicio, LocalDateTime fechaFin);
    Optional<DatosDTO> buscarPorId(Long id);
    // método para buscar por documento
    List<DatosDTO> buscarPorDocumento(String documento);
    DatosDTO guardar(DatosDTO datos);

    void eliminar(Long id);
}
