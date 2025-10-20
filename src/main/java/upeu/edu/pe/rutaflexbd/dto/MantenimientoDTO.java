package upeu.edu.pe.rutaflexbd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class MantenimientoDTO {
    private Long idMantenimiento;
    private Long idVehiculo;
    private String tipoMantenimientoDescripcion;
    private String tipoUrgenciaDescripcion;
    private LocalDate fecha;
    private String diagnostico;
}
