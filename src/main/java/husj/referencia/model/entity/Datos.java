package husj.referencia.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "ref_datos", schema = "public")
@Getter
@Setter
public class Datos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ref_datos")
    private Long id;

    @Column(name = "fecha_comentario")
    private LocalDate fechaComentario;

    @Column(name = "fecha")
    private LocalDate fecha;

    @Column(name = "nombres")
    private String nombres;

    @Column(name = "apellidos")
    private String apellidos;

    @Column(name = "identificacion")
    private String identificacion;

    @Column(name = "edad")
    private Integer edad;

    @Column(name = "sexo")
    private String sexo;

    @Column(name = "entidad_social")
    private String entidadSocial;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_hospital")
    private Hospital hospital;

    @Column(name = "medico_sol_remi")
    private String medicoSolicitanteRemision;

    @Column(name = "especialidad_sol_remi")
    private String especialidadSolicitanteRemision;

    @Column(name = "diagnostico_remi")
    private String diagnosticoRemision;

    @Column(name = "nombre_per_reci_comen")
    private String nombrePersonaRecibeComentario;

    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;

    @Column(name = "fc")
    private String fc;

    @Column(name = "fr")
    private String fr;

    @Column(name = "ta")
    private String ta;

    @Column(name = "temperatura")
    private String temperatura;

    @Column(name = "sodos")
    private String sodos;

    @Column(name = "glasgow")
    private String glasgow;

    @Column(name = "escala_dolor_visual")
    private String escalaDolorVisual;

    @Column(name = "requiere_aislamiento")
    private Boolean requiereAislamiento;

    @Column(name = "enviada_urg_vital")
    private Boolean enviadaUrgenciaVital;

    @Column(name = "causa_remi_nivel_iii")
    private String causaRemisionNivelIII;

    @Column(name = "estado")
    private String estado;

    @Column(name = "causa_rechazo")
    private String causaRechazo;

    @Column(name = "nom_med_reg_decision")
    private String nombreMedicoRegistraDecision;

}
