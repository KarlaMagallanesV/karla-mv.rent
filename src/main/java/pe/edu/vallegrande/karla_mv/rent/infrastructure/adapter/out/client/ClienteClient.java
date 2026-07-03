package pe.edu.vallegrande.karla_mv.rent.infrastructure.adapter.out.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import pe.edu.vallegrande.karla_mv.rent.domain.model.Cliente;
import reactor.core.publisher.Mono;

@Component
public class ClienteClient {

    private final WebClient webClient;

    public ClienteClient(WebClient.Builder webClientBuilder, @Value("${cliente.service.url}") String clienteServiceUrl) {
        this.webClient = webClientBuilder.baseUrl(clienteServiceUrl).build();
    }

    public Mono<Cliente> getClienteById(Integer id) {
        return webClient.get()
                .uri("/{id}", id)
                .retrieve()
                .bodyToMono(Cliente.class);
    }
}
