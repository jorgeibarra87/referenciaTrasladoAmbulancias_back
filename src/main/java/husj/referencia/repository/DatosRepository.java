package husj.referencia.repository;

import husj.referencia.model.entity.Datos;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface DatosRepository extends JpaRepository<Datos, Long> {

    // filtrar por el campo 'fecha'
    Page<Datos> findByFechaBetween(LocalDateTime fechaInicio, LocalDate fechaFin, Pageable pageable);

    // filtrar por el campo 'fecha'
    List<Datos> findByFechaBetween(LocalDateTime fechaInicio, LocalDateTime fechaFin);

    // método para búsqueda por identificación
    List<Datos> findByIdentificacion(String identificacion);

}