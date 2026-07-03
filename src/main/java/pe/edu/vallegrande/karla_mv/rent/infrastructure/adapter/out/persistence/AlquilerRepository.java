package pe.edu.vallegrande.karla_mv.rent.infrastructure.adapter.out.persistence;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import pe.edu.vallegrande.karla_mv.rent.domain.model.Alquiler;

public interface AlquilerRepository extends ReactiveCrudRepository<Alquiler, Integer> {
}
