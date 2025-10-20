package upeu.edu.pe.rutaflexbd.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "VEHICULO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"soats", "mantenimientos", "servicios"})
public class Vehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDVEHICULO")
    private Long idVehiculo;

    @NotBlank(message = "La placa no puede estar vacía")
    @Column(name = "PLACA", length = 7, nullable = false)
    private String placa;

    @NotBlank(message = "La marca no puede estar vacía")
    @Column(name = "MARCA", length = 30, nullable = false)
    private String marca;

    @NotBlank(message = "El modelo no puede estar vacío")
    @Column(name = "MODELO", length = 30, nullable = false)
    private String modelo;

    @NotNull(message = "La capacidad es obligatoria")
    @Positive(message = "La capacidad debe ser positiva")
    @Column(name = "CAPACIDAD", nullable = false)
    private Integer capacidad;

    @OneToMany(mappedBy = "vehiculo", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Soat> soats = new ArrayList<>();

    @OneToMany(mappedBy = "vehiculo", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Mantenimiento> mantenimientos = new ArrayList<>();

    @OneToMany(mappedBy = "vehiculo", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Servicio> servicios = new ArrayList<>();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vehiculo)) return false;
        Vehiculo that = (Vehiculo) o;
        return Objects.equals(idVehiculo, that.idVehiculo);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}