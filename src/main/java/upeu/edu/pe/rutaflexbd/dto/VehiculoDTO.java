package upeu.edu.pe.rutaflexbd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class VehiculoDTO {
    private Long idVehiculo;
    private String placa;
    private String marca;
    private String modelo;
    private Integer capacidad;
}