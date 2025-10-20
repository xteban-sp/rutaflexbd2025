package upeu.edu.pe.rutaflexbd.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "TIENDA")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "detalles")
public class Tienda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDTIENDA")
    private Long idTienda;

    @NotBlank(message = "La dirección no puede estar vacía")
    @Column(name = "DIRECCION", length = 100, nullable = false)
    private String direccion;

    @NotBlank(message = "El nombre no puede estar vacío")
    @Column(name = "NOMBRE", length = 50, nullable = false)
    private String nombre;

    @NotBlank(message = "El distrito no puede estar vacío")
    @Column(name = "DISTRITO", length = 50, nullable = false)
    private String distrito;

    @OneToMany(mappedBy = "tienda", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Detalle> detalles = new ArrayList<>();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Tienda)) return false;
        Tienda that = (Tienda) o;
        return Objects.equals(idTienda, that.idTienda);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
