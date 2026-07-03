package pe.edu.vallegrande.karla_mv.rent.infrastructure.adapter.out.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import pe.edu.vallegrande.karla_mv.rent.domain.model.Alquiler;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class AlquilerRepositoryAdapter {

    private final AlquilerRepository alquilerRepository;

    public Mono<Alquiler> save(Alquiler alquiler) {
        return alquilerRepository.save(alquiler);
    }

    public Mono<Alquiler> findById(Integer id) {
        return alquilerRepository.findById(id);
    }

    public Flux<Alquiler> findAll() {
        return alquilerRepository.findAll();
    }

    public Mono<Void> deleteById(Integer id) {
        return alquilerRepository.deleteById(id);
    }
}
