package pe.edu.vallegrande.karla_mv.rent.infrastructure.adapter.in.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import pe.edu.vallegrande.karla_mv.rent.application.service.AlquilerService;
import pe.edu.vallegrande.karla_mv.rent.domain.model.Alquiler;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/alquileres")
@RequiredArgsConstructor
public class AlquilerRest {

    private final AlquilerService alquilerService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Alquiler> createAlquiler(@RequestBody Alquiler alquiler) {
        return alquilerService.createAlquiler(alquiler);
    }

    @GetMapping("/{id}")
    public Mono<Alquiler> getAlquilerById(@PathVariable Integer id) {
        return alquilerService.getAlquilerById(id);
    }

    @GetMapping
    public Flux<Alquiler> getAllAlquileres() {
        return alquilerService.getAllAlquileres();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deleteAlquiler(@PathVariable Integer id) {
        return alquilerService.deleteAlquiler(id);
    }
}
