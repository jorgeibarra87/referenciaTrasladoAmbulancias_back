package husj.referencia.model.dto.response;

import husj.referencia.model.dto.IngresoDTO;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class DatosResDTO {
    private String nombres;
    private String apellidos;
    private String identificacion;
    private Integer edad;
    private String sexo;
    private String entidadSocial;
    private HospitalResDTO hospital;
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
