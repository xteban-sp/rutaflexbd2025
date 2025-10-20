package upeu.edu.pe.rutaflexbd.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "TIPO_SOAT")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "soats")
public class TipoSoat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDTIPO_SOAT")
    private Long idTipoSoat;

    @NotBlank(message = "La descripción no puede estar vacía")
    @Column(name = "DESCRIPCION", length = 50, nullable = false)
    private String descripcion;

    @OneToMany(mappedBy = "tipoSoat", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Soat> soats = new ArrayList<>();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TipoSoat)) return false;
        TipoSoat that = (TipoSoat) o;
        return Objects.equals(idTipoSoat, that.idTipoSoat);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}