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
@Table(name = "ref_datos")
@Getter
@Setter
public class Datos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ref_datos")
    private Long id;
    @Column(name = "fecha_comentario")
    private LocalDate fechaComentario;
    @Column(nullable = false)
    private LocalDateTime fecha;
    @Column(nullable = false)
    private String nombres;
    @Column(nullable = false)
    private String apellidos;
    @Column(nullable = false)
    private String identificacion;
    @Column(nullable = false)
    private Integer edad;
    @Column(nullable = false)
    private String sexo;
    @Column(name = "entidad_social", nullable = false)
    private String entidadSocial;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_hospital")
    private Hospital hospital;
    @Column(name = "medico_sol_remi", nullable = false)
    private String medicoSolicitanteRemision;
    @Column(name = "especialidad_sol_remi", columnDefinition = "TEXT", nullable = false)
    private String especialidadSolicitanteRemision;
    @Column(name = "diagnostico_remi", columnDefinition = "TEXT", nullable = false)
    private String diagnosticoRemision;
    @Column(name = "nombre_per_reci_comen", columnDefinition = "TEXT", nullable = false)
    private String nombrePersonaRecibeComentario;
    @Column(name = "observaciones", columnDefinition = "TEXT", nullable = false)
    private String observaciones;
    @Column(name = "fc", columnDefinition = "TEXT", nullable = false)
    private String fc;
    @Column(name = "fr", columnDefinition = "TEXT", nullable = false)
    private String fr;
    @Column(name = "ta", columnDefinition = "TEXT", nullable = false)
    private String ta;
    @Column(name = "temperatura", columnDefinition = "TEXT", nullable = false)
    private String temperatura;
    @Column(name = "sodos", columnDefinition = "TEXT", nullable = false)
    private String sodos;
    @Column(name = "glasgow", columnDefinition = "TEXT", nullable = false)
    private String glasgow;
    @Column(name = "escala_dolor_visual", columnDefinition = "TEXT", nullable = false)
    private Integer escalaDolorVisual;
    @Column(name = "requiere_aislamiento", columnDefinition = "TEXT", nullable = false)
    private Integer requiereAislamiento;
    @Column(name = "enviada_urg_vital", columnDefinition = "TEXT", nullable = false)
    private Integer enviadaUrgenciaVital;
    @Column(name = "causa_remi_nivel_lll", columnDefinition = "TEXT", nullable = false)
    private String causaRemisionNivelLLL;
    @Column(name = "estado", columnDefinition = "TEXT", nullable = false)
    private Integer estado;
    @Column(name = "causa_rechazo", columnDefinition = "TEXT")
    private String causaRechazo;
    @Column(name = "nom_med_reg_decision", columnDefinition = "TEXT", nullable = false)
    private String nombreMedicoRegistraDecision;
    @OneToMany(mappedBy = "datos", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Ingreso> ingresos;

    @PrePersist
    public void prePersist() {
        fecha = LocalDateTime.now();
        fechaComentario = LocalDate.now();
    }
}
