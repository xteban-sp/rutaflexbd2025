package upeu.edu.pe.rutaflexbd.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "ESTADO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"servicios", "detalles"})
public class Estado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDESTADO")
    private Long idEstado;

    @NotBlank(message = "La descripción no puede estar vacía")
    @Column(name = "DESCRIPCION", length = 50, nullable = false)
    private String descripcion;

    @NotBlank(message = "El tipo no puede estar vacío")
    @Column(name = "TIPO", length = 20, nullable = false)
    private String tipo;

    @OneToMany(mappedBy = "estado", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Servicio> servicios = new ArrayList<>();

    @OneToMany(mappedBy = "estado", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Detalle> detalles = new ArrayList<>();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Estado)) return false;
        Estado that = (Estado) o;
        return Objects.equals(idEstado, that.idEstado);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
