package upeu.edu.pe.rutaflexbd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class SoatDTO {
    private Long idSoat;
    private Long idEmpresaSoat;      // Solo ID
    private Long idVehiculo;         // Solo ID
    private Long idTipoSoat;         // Solo ID
    private String nroPoliza;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
}
