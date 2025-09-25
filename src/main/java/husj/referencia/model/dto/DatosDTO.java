package husj.referencia.model.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class DatosDTO {
    private Long id;
    private LocalDate fechaComentario;
    private LocalDateTime fecha;
    private String nombres;
    private String apellidos;
    private String identificacion;
    private Integer edad;
    private String sexo;
    private String entidadSocial;
    private Long idHospital; // relación con Hospital
    private String observaciones;
}
