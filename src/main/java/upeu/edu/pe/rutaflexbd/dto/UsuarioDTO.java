package upeu.edu.pe.rutaflexbd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UsuarioDTO {
    private Long idUsuario;
    private String usuario;
    private String email;
    private String telefono;
    // Nota: No se incluye 'clave' por seguridad
}
