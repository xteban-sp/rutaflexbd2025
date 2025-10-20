package upeu.edu.pe.rutaflexbd.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "CHOFER")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "servicios")
public class Chofer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_CHOFER")
    private Long idChofer;

    @NotBlank(message = "Los nombres no pueden estar vacíos")
    @Column(name = "NOMBRES", length = 50, nullable = false)
    private String nombres;

    @NotBlank(message = "Los apellidos no pueden estar vacíos")
    @Column(name = "APELLIDOS", length = 50, nullable = false)
    private String apellidos;

    @NotBlank(message = "El DNI no puede estar vacío")
    @Pattern(regexp = "\\d{8}", message = "El DNI debe tener 8 dígitos")
    @Column(name = "DNI", length = 8, nullable = false)
    private String dni;

    @NotBlank(message = "La licencia no puede estar vacía")
    @Column(name = "LICENCIA", length = 20, nullable = false)
    private String licencia;

    @NotBlank(message = "El teléfono no puede estar vacío")
    @Column(name = "TELEFONO", length = 15, nullable = false)
    private String telefono;

    @OneToMany(mappedBy = "chofer", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Servicio> servicios = new ArrayList<>();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Chofer)) return false;
        Chofer that = (Chofer) o;
        return Objects.equals(idChofer, that.idChofer);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
