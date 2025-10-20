package upeu.edu.pe.rutaflexbd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ChoferDTO {
    private Long idChofer;
    private String nombres;
    private String apellidos;
    private String dni;
    private String licencia;
    private String telefono;
}