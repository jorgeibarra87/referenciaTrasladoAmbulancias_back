package husj.referencia.service;

import husj.referencia.model.dto.DatosDTO;
import org.springframework.data.domain.Page;


import java.util.Optional;

public interface DatosService {
    Page<DatosDTO> listarDatos(int page, int size);

    Optional<DatosDTO> buscarPorId(Long id);

    DatosDTO guardar(DatosDTO datos);

    void eliminar(Long id);
}
