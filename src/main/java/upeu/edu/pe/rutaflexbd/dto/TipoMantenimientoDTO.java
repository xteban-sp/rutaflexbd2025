package upeu.edu.pe.rutaflexbd.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TipoMantenimientoDTO {
    private Long idTipoMantenimiento;
    private String descripcion;
}
