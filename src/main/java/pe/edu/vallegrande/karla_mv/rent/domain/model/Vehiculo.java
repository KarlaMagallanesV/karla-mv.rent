package pe.edu.vallegrande.karla_mv.rent.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Vehiculo {
    private Integer id;
    private String marca;
    private String modelo;
    private String placa;
    private BigDecimal precioPorDia;
    private Boolean disponible;
}
