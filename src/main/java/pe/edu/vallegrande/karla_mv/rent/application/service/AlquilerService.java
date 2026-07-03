package pe.edu.vallegrande.karla_mv.rent.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.edu.vallegrande.karla_mv.rent.domain.model.Alquiler;
import pe.edu.vallegrande.karla_mv.rent.domain.model.Cliente;
import pe.edu.vallegrande.karla_mv.rent.domain.model.Vehiculo;
import pe.edu.vallegrande.karla_mv.rent.infrastructure.adapter.out.client.ClienteClient;
import pe.edu.vallegrande.karla_mv.rent.infrastructure.adapter.out.client.VehiculoClient;
import pe.edu.vallegrande.karla_mv.rent.infrastructure.adapter.out.persistence.AlquilerRepositoryAdapter;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class AlquilerService {

    private final AlquilerRepositoryAdapter alquilerRepositoryAdapter;
    private final ClienteClient clienteClient;
    private final VehiculoClient vehiculoClient;

    public Mono<Alquiler> createAlquiler(Alquiler alquiler) {
        return clienteClient.getClienteById(alquiler.getClienteId())
                .zipWith(vehiculoClient.getVehiculoById(alquiler.getVehiculoId()))
                .flatMap(tuple -> {
                    Cliente cliente = tuple.getT1();
                    Vehiculo vehiculo = tuple.getT2();
                    if (vehiculo.getDisponible() == null || vehiculo.getDisponible()) {
                        BigDecimal total = vehiculo.getPrecioPorDia().multiply(BigDecimal.valueOf(alquiler.getDias()));
                        alquiler.setTotal(total);
                        alquiler.setEstado("ACTIVO");
                        return alquilerRepositoryAdapter.save(alquiler);
                    } else {
                        return Mono.error(new RuntimeException("Vehículo no disponible"));
                    }
                });
    }

    public Mono<Alquiler> getAlquilerById(Integer id) {
        return alquilerRepositoryAdapter.findById(id);
    }

    public Flux<Alquiler> getAllAlquileres() {
        return alquilerRepositoryAdapter.findAll();
    }

    public Mono<Void> deleteAlquiler(Integer id) {
        return alquilerRepositoryAdapter.deleteById(id);
    }
}
