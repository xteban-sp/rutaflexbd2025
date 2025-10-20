package upeu.edu.pe.rutaflexbd.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "SOAT")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"empresaSoat", "vehiculo", "tipoSoat"})
public class Soat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDSOAT")
    private Long idSoat;

    @NotNull(message = "La empresa SOAT es obligatoria")
    @ManyToOne
    @JoinColumn(name = "IDEMPRESA_SOAT", nullable = false)
    private EmpresaSoat empresaSoat;

    @NotNull(message = "El vehículo es obligatorio")
    @ManyToOne
    @JoinColumn(name = "IDVEHICULO", nullable = false)
    private Vehiculo vehiculo;

    @NotNull(message = "El tipo de SOAT es obligatorio")
    @ManyToOne
    @JoinColumn(name = "IDTIPO_SOAT", nullable = false)
    private TipoSoat tipoSoat;

    @Column(name = "NRO_POLIZA", length = 30, nullable = false)
    private String nroPoliza;

    @NotNull(message = "La fecha de inicio es obligatoria")
    @Column(name = "FECHA_INICIO", nullable = false)
    private LocalDate fechaInicio;

    @NotNull(message = "La fecha de fin es obligatoria")
    @Column(name = "FECHA_FIN", nullable = false)
    private LocalDate fechaFin;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Soat)) return false;
        Soat that = (Soat) o;
        return Objects.equals(idSoat, that.idSoat);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
