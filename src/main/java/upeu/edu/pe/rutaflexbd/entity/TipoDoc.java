package upeu.edu.pe.rutaflexbd.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "TIPO_DOC")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "docServicios")
public class TipoDoc {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDTIPO_DOC")
    private Long idTipoDoc;

    @NotBlank(message = "La descripción no puede estar vacía")
    @Column(name = "DESCRIPCION", length = 50, nullable = false)
    private String descripcion;

    @OneToMany(mappedBy = "tipoDoc", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<DocServicio> docServicios = new ArrayList<>();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TipoDoc)) return false;
        TipoDoc that = (TipoDoc) o;
        return Objects.equals(idTipoDoc, that.idTipoDoc);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
