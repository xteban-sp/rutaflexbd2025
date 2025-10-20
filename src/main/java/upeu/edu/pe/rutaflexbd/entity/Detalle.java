package upeu.edu.pe.rutaflexbd.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.Objects;

@Entity
@Table(name = "DETALLE")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"servicio", "tienda", "estado"})
public class Detalle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDDETALLE")
    private Long idDetalle;

    @NotBlank(message = "El código de entrega no puede estar vacío")
    @Column(name = "COD_ENTREGA", length = 50, nullable = false)
    private String codEntrega;

    @NotNull(message = "El peso es obligatorio")
    @Column(name = "PESO", nullable = false, columnDefinition = "BINARY_DOUBLE") // <-- AÑADE ESTO
    private Double peso;

    @NotNull(message = "El volumen es obligatorio")
    @Column(name = "VOLUMEN_M3", nullable = false, columnDefinition = "BINARY_DOUBLE") // <-- AÑADE ESTO
    private Double volumenM3;

    @NotBlank(message = "La ruta no puede estar vacía")
    @Column(name = "RUTA", length = 100, nullable = false)
    private String ruta;

    @Column(name = "ALMACEN", length = 50)
    private String almacen;

    @Column(name = "VH_INICIO", length = 20)
    private String vhInicio;

    @Column(name = "VH_FINAL", length = 20)
    private String vhFinal;

    @Column(name = "OBSERVACION_CLIENTE", length = 100)
    private String observacionCliente;

    @NotNull(message = "El servicio es obligatorio")
    @ManyToOne
    @JoinColumn(name = "IDSERVICIO", nullable = false)
    @JsonIgnoreProperties("detalles") // ← Ignora la propiedad "detalles" del Servicio
    private Servicio servicio;

    @NotNull(message = "La tienda es obligatoria")
    @ManyToOne
    @JoinColumn(name = "IDTIENDA", nullable = false)
    private Tienda tienda;

    @NotNull(message = "El estado es obligatorio")
    @ManyToOne
    @JoinColumn(name = "IDESTADO", nullable = false)
    private Estado estado;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Detalle)) return false;
        Detalle that = (Detalle) o;
        return Objects.equals(idDetalle, that.idDetalle);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
