package husj.referencia.model.entity;

import husj.referencia.model.entity.catalogo.ArchivoCat;
import husj.referencia.model.entity.catalogo.AuxiliarAmbulanciaCat;
import husj.referencia.model.entity.catalogo.AuxiliarReferenciaCat;
import husj.referencia.model.entity.catalogo.TipoTrasladoCat;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "traslado", uniqueConstraints = {@UniqueConstraint(columnNames = "INGRESO")})
@Getter
@Setter
public class Traslado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_TRASLADO")
    private Long id;
    @Column(name = "FECHA_TRASLADO", nullable = false)
    private LocalDateTime fechaTraslado;
    @Column(name = "NOM_PACIENTE", nullable = false, length = 150)
    private String nomPaciente;
    @Column(name = "DOCUMENTO", nullable = false, length = 255)
    private String documento;
    @Column(name = "INGRESO", length = 20)
    private String ingreso;
    @Column(name = "EPS", nullable = false, length = 150)
    private String eps;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_TIPO_TRASLADO", nullable = false)
    private TipoTrasladoCat tipoTraslado;

    @Column(name = "SERVICIO", nullable = false, length = 255)
    private String servicio;
    @Column(name = "DESTINO", nullable = false, length = 255)
    private String destino;
    @Column(name = "CIUDAD", nullable = false, length = 255)
    private String ciudad;
    @Column(name = "AUTORIZACION", nullable = false, length = 255)
    private String autorizacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_AUXILIAR_REFERENCIA")
    private AuxiliarReferenciaCat auxiliarReferencia;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_AUXILIAR_AMBULANCIA")
    private AuxiliarAmbulanciaCat auxiliarAmbulancia;

    @Column(name = "MEDICAMENTOS", nullable = false, length = 255)
    private List<String> medicamentos;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_ARCHIVO", nullable = false)
    private ArchivoCat archivo;

    @Column(name = "OBSERVACIONES", columnDefinition = "TEXT")
    private String observaciones;
    @Column(name = "ESTADO", nullable = false)
    private String estado;

}
