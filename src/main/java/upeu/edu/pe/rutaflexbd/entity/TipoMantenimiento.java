package upeu.edu.pe.rutaflexbd.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "TIPO_MANTENIMIENTO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "mantenimientos")
public class TipoMantenimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDTIPO_MANTENIMIENTO")
    private Long idTipoMantenimiento;

    @NotBlank(message = "La descripción no puede estar vacía")
    @Column(name = "DESCRIPCION", length = 50, nullable = false)
    private String descripcion;

    @OneToMany(mappedBy = "tipoMantenimiento", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Mantenimiento> mantenimientos = new ArrayList<>();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TipoMantenimiento)) return false;
        TipoMantenimiento that = (TipoMantenimiento) o;
        return Objects.equals(idTipoMantenimiento, that.idTipoMantenimiento);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
