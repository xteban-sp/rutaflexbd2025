package upeu.edu.pe.rutaflexbd.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "TIPO_URGENCIA")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "mantenimientos")
public class TipoUrgencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDTIPO_URGENCIA")
    private Long idTipoUrgencia;

    @NotBlank(message = "La descripción no puede estar vacía")
    @Column(name = "DESCRIPCION", length = 30, nullable = false)
    private String descripcion;

    @OneToMany(mappedBy = "tipoUrgencia", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Mantenimiento> mantenimientos = new ArrayList<>();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TipoUrgencia)) return false;
        TipoUrgencia that = (TipoUrgencia) o;
        return Objects.equals(idTipoUrgencia, that.idTipoUrgencia);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
