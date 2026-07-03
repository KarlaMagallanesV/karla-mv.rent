package pe.edu.vallegrande.karla_mv.rent.infrastructure.adapter.out.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import pe.edu.vallegrande.karla_mv.rent.domain.model.Vehiculo;
import reactor.core.publisher.Mono;

@Component
public class VehiculoClient {

    private final WebClient webClient;

    public VehiculoClient(WebClient.Builder webClientBuilder, @Value("${vehiculo.service.url}") String vehiculoServiceUrl) {
        this.webClient = webClientBuilder.baseUrl(vehiculoServiceUrl).build();
    }

    public Mono<Vehiculo> getVehiculoById(Integer id) {
        return webClient.get()
                .uri("/{id}", id)
                .retrieve()
                .bodyToMono(Vehiculo.class);
    }
}
