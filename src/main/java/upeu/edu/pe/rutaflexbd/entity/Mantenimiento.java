package upeu.edu.pe.rutaflexbd.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "MANTENIMIENTO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"vehiculo", "tipoMantenimiento", "tipoUrgencia"})
public class Mantenimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDMANTENIMIENTO")
    private Long idMantenimiento;

    @NotNull(message = "El vehículo es obligatorio")
    @ManyToOne
    @JoinColumn(name = "IDVEHICULO", nullable = false)
    private Vehiculo vehiculo;

    @NotNull(message = "El tipo de mantenimiento es obligatorio")
    @ManyToOne
    @JoinColumn(name = "IDTIPO_MANTENIMIENTO", nullable = false)
    private TipoMantenimiento tipoMantenimiento;

    @NotNull(message = "El tipo de urgencia es obligatorio")
    @ManyToOne
    @JoinColumn(name = "IDTIPO_URGENCIA", nullable = false)
    private TipoUrgencia tipoUrgencia;

    @NotNull(message = "La fecha es obligatoria")
    @Column(name = "FECHA", nullable = false)
    private LocalDate fecha;

    @Column(name = "DIAGNOSTICO", length = 30)
    private String diagnostico;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Mantenimiento)) return false;
        Mantenimiento that = (Mantenimiento) o;
        return Objects.equals(idMantenimiento, that.idMantenimiento);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
