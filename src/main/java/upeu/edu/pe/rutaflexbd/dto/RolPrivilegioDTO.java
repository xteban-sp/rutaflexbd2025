package upeu.edu.pe.rutaflexbd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class RolPrivilegioDTO {
    private Long idRolPrivilegio;
    private Long idRol;
    private Long idPrivilegio;
}