package husj.referencia.model.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class DatosDTO {
    private Long id;
//    private LocalDate fechaComentario;
//    private LocalDateTime fecha;
    private String nombres;
    private String apellidos;
    private String identificacion;
    private Integer edad;
    private String sexo;
    private String entidadSocial;
    private Long idHospital; // relación con Hospital
    private String medicoSolicitanteRemision;
    private String especialidadSolicitanteRemision;
    private String diagnosticoRemision;
    private String nombrePersonaRecibeComentario;
    private String observaciones;
    private String fc;
    private String fr;
    private String ta;
    private String temperatura;
    private String sodos;
    private String glasgow;
    private Integer escalaDolorVisual;
    private Integer requiereAislamiento;
    private Integer enviadaUrgenciaVital;
    private String causaRemisionNivelLLL;
    private Integer estado;
    private String causaRechazo;
    private String nombreMedicoRegistraDecision;
    private List<IngresoDTO> ingresos;
}
