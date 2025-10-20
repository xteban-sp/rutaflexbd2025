package upeu.edu.pe.rutaflexbd.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "PRIVILEGIO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "rolPrivilegios")
public class Privilegio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDPRIVILEGIO")
    private Long idPrivilegio;

    @NotBlank(message = "La descripción no puede estar vacía")
    @Column(name = "DESCRIPCION", length = 50, nullable = false)
    private String descripcion;

    @OneToMany(mappedBy = "privilegio", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<RolPrivilegio> rolPrivilegios = new ArrayList<>();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Privilegio)) return false;
        Privilegio that = (Privilegio) o;
        return Objects.equals(idPrivilegio, that.idPrivilegio);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
