package husj.referencia.repository;

import husj.referencia.model.entity.catalogo.ArchivoCat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ArchivoCatRepository extends JpaRepository<ArchivoCat, Long> {
    Optional<ArchivoCat> findByCodigo(String codigo);
}
