package husj.referencia.repository;

import husj.referencia.model.entity.Datos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DatosRepository extends JpaRepository<Datos, Long> {
}