package husj.referencia.model.dto;

import husj.referencia.model.entity.Datos;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class IngresoDTO {
    private Long id;
    private LocalDate fechaIngreso;
}
