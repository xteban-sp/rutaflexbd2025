package upeu.edu.pe.rutaflexbd.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.Objects;

@Entity
@Table(name = "DOC_SERVICIO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"servicio", "tipoDoc"})
public class DocServicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDDOC_SERVICIO")
    private Long idDocServicio;

    @NotNull(message = "El servicio es obligatorio")
    @ManyToOne
    @JoinColumn(name = "IDSERVICIO", nullable = false)
    private Servicio servicio;

    @NotNull(message = "El tipo de documento es obligatorio")
    @ManyToOne
    @JoinColumn(name = "IDTIPO_DOC", nullable = false)
    private TipoDoc tipoDoc;

    @NotBlank(message = "El código no puede estar vacío")
    @Column(name = "CODIGO", length = 50, nullable = false)
    private String codigo;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DocServicio)) return false;
        DocServicio that = (DocServicio) o;
        return Objects.equals(idDocServicio, that.idDocServicio);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
