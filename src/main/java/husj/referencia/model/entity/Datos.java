package husj.referencia.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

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
    private LocalDateTime fecha;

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

    @Column(name = "especialidad_sol_remi", columnDefinition = "TEXT")
    private String especialidadSolicitanteRemision;

    @Column(name = "diagnostico_remi", columnDefinition = "TEXT")
    private String diagnosticoRemision;

    @Column(name = "nombre_per_reci_comen", columnDefinition = "TEXT")
    private String nombrePersonaRecibeComentario;

    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;

    @Column(name = "fc", columnDefinition = "TEXT")
    private String fc;

    @Column(name = "fr", columnDefinition = "TEXT")
    private String fr;

    @Column(name = "ta", columnDefinition = "TEXT")
    private String ta;

    @Column(name = "temperatura", columnDefinition = "TEXT")
    private String temperatura;

    @Column(name = "sodos", columnDefinition = "TEXT")
    private String sodos;

    @Column(name = "glasgow", columnDefinition = "TEXT")
    private String glasgow;

    @Column(name = "escala_dolor_visual", columnDefinition = "TEXT")
    private String escalaDolorVisual;

    @Column(name = "requiere_aislamiento", columnDefinition = "TEXT")
    private Integer requiereAislamiento;

    @Column(name = "enviada_urg_vital", columnDefinition = "TEXT")
    private Integer enviadaUrgenciaVital;

    @Column(name = "causa_remi_nivel_lll", columnDefinition = "TEXT")
    private String causaRemisionNivelLLL;

    @Column(name = "estado", columnDefinition = "TEXT")
    private String estado;

    @Column(name = "causa_rechazo", columnDefinition = "TEXT")
    private String causaRechazo;

    @Column(name = "nom_med_reg_decision", columnDefinition = "TEXT")
    private String nombreMedicoRegistraDecision;

}
