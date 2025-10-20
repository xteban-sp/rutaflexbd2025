package upeu.edu.pe.rutaflexbd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TiendaDTO {
    private Long idTienda;
    private String direccion;
    private String nombre;
    private String distrito;
}
