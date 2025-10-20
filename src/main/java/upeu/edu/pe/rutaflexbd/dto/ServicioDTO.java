package upeu.edu.pe.rutaflexbd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ServicioDTO {
    private Long idServicio;
    private VehiculoDTO vehiculo;
    private ChoferDTO chofer;
    private ClienteDTO cliente;
    private UsuarioDTO usuario;
    private EstadoDTO estado;
    private String estadoCodigo;
    private String observacion;
    private LocalDate fecha;
}
