package upeu.edu.pe.rutaflexbd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class DocServicioDTO {
    private Long idDocServicio;
    private Long idServicio;
    private String tipoDocDescripcion; // Solo descripción, no objeto completo
    private String codigo;
}