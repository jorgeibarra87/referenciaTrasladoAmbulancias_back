package husj.referencia.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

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

    @NotEmpty
    @Column(name = "nombres")
    private String nombres;

    @NotEmpty
    @Column(name = "apellidos")
    private String apellidos;

    @NotEmpty
    @Column(name = "identificacion")
    private String identificacion;

    @NotNull
    @Column(name = "edad")
    private Integer edad;

    @NotEmpty
    @Column(name = "sexo")
    private String sexo;

    @NotEmpty
    @Column(name = "entidad_social")
    private String entidadSocial;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_hospital")
    private Hospital hospital;

    @NotEmpty
    @Column(name = "medico_sol_remi")
    private String medicoSolicitanteRemision;

    @NotEmpty
    @Column(name = "especialidad_sol_remi", columnDefinition = "TEXT")
    private String especialidadSolicitanteRemision;

    @NotEmpty
    @Column(name = "diagnostico_remi", columnDefinition = "TEXT")
    private String diagnosticoRemision;

    @NotEmpty
    @Column(name = "nombre_per_reci_comen", columnDefinition = "TEXT")
    private String nombrePersonaRecibeComentario;

    @NotEmpty
    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;

    @NotEmpty
    @Column(name = "fc", columnDefinition = "TEXT")
    private String fc;

    @NotEmpty
    @Column(name = "fr", columnDefinition = "TEXT")
    private String fr;

    @NotEmpty
    @Column(name = "ta", columnDefinition = "TEXT")
    private String ta;

    @NotEmpty
    @Column(name = "temperatura", columnDefinition = "TEXT")
    private String temperatura;

    @NotEmpty
    @Column(name = "sodos", columnDefinition = "TEXT")
    private String sodos;

    @NotEmpty
    @Column(name = "glasgow", columnDefinition = "TEXT")
    private String glasgow;

    @NotNull
    @Column(name = "escala_dolor_visual", columnDefinition = "TEXT")
    private Integer escalaDolorVisual;

    @NotNull
    @Column(name = "requiere_aislamiento", columnDefinition = "TEXT")
    private Integer requiereAislamiento;

    @NotNull
    @Column(name = "enviada_urg_vital", columnDefinition = "TEXT")
    private Integer enviadaUrgenciaVital;

    @NotEmpty
    @Column(name = "causa_remi_nivel_lll", columnDefinition = "TEXT")
    private String causaRemisionNivelLLL;

    @NotNull
    @Column(name = "estado", columnDefinition = "TEXT")
    private Integer estado;

    @Column(name = "causa_rechazo", columnDefinition = "TEXT")
    private String causaRechazo;

    @NotEmpty
    @Column(name = "nom_med_reg_decision", columnDefinition = "TEXT")
    private String nombreMedicoRegistraDecision;

    //relación con ingresos
    @OneToMany(mappedBy = "datos", fetch = FetchType.LAZY)
    private List<Ingreso> ingresos;

}
