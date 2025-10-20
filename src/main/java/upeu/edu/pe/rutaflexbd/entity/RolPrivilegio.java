package upeu.edu.pe.rutaflexbd.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.Objects;

@Entity
@Table(name = "ROL_PRIVILEGIO")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"rol", "privilegio"})
public class RolPrivilegio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDROL_PRIVILEGIO")
    private Long idRolPrivilegio;

    @NotNull(message = "El rol es obligatorio")
    @ManyToOne
    @JoinColumn(name = "IDROL", nullable = false)
    private Rol rol;

    @NotNull(message = "El privilegio es obligatorio")
    @ManyToOne
    @JoinColumn(name = "IDPRIVILEGIO", nullable = false)
    private Privilegio privilegio;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof RolPrivilegio)) return false;
        RolPrivilegio that = (RolPrivilegio) o;
        return Objects.equals(idRolPrivilegio, that.idRolPrivilegio);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
