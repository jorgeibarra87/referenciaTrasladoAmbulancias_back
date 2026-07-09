package husj.referencia.repository;

import husj.referencia.model.entity.catalogo.AuxiliarReferenciaCat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AuxiliarReferenciaCatRepository extends JpaRepository<AuxiliarReferenciaCat, Long> {
    Optional<AuxiliarReferenciaCat> findByNombre(String nombre);
}
