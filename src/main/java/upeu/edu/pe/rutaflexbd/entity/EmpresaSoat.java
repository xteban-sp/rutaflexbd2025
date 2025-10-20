package upeu.edu.pe.rutaflexbd.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "EMPRESA_SOAT")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "soats")
public class EmpresaSoat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDEMPRESA_SOAT")
    private Long idEmpresaSoat;

    @NotBlank(message = "El nombre no puede estar vacío")
    @Column(name = "NOMBRE", length = 50, nullable = false)
    private String nombre;

    @NotBlank(message = "El RUC no puede estar vacío")
    @Pattern(regexp = "\\d{11}", message = "El RUC debe tener 11 dígitos")
    @Column(name = "RUC", length = 11, nullable = false)
    private String ruc;

    @OneToMany(mappedBy = "empresaSoat", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Soat> soats = new ArrayList<>();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof EmpresaSoat)) return false;
        EmpresaSoat that = (EmpresaSoat) o;
        return Objects.equals(idEmpresaSoat, that.idEmpresaSoat);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}