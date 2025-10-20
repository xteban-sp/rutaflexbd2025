package upeu.edu.pe.rutaflexbd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class EmpresaSoatDTO {
    private Long idEmpresaSoat;
    private String nombre;
    private String ruc;
}
