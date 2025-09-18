package husj.referencia.service;

import husj.referencia.model.dto.IngresoDTO;
import org.springframework.data.domain.Page;

import java.util.Optional;

public interface IngresoService {
    Page<IngresoDTO> ListarIngreso(int page, int size);

    Optional<IngresoDTO> buscarPorId(Long id);

    IngresoDTO guardar(IngresoDTO ingreso);

    void eliminar(Long id);
}
