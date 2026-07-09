package husj.referencia.repository;

import husj.referencia.model.entity.catalogo.AuxiliarAmbulanciaCat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AuxiliarAmbulanciaCatRepository extends JpaRepository<AuxiliarAmbulanciaCat, Long> {
    Optional<AuxiliarAmbulanciaCat> findByNombre(String nombre);
}
