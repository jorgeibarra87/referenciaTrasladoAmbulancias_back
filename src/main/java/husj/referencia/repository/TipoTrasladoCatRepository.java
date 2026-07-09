package husj.referencia.repository;

import husj.referencia.model.entity.catalogo.TipoTrasladoCat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TipoTrasladoCatRepository extends JpaRepository<TipoTrasladoCat, Long> {
    Optional<TipoTrasladoCat> findByCodigo(String codigo);
}
