package upeu.edu.pe.rutaflexbd.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.Objects;

@Entity
@Table(name = "USUARIO_ROL")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"usuario", "rol"})
public class UsuarioRol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDUSUARIO_ROL")
    private Long idUsuarioRol;

    @NotNull(message = "El usuario es obligatorio")
    @ManyToOne
    @JoinColumn(name = "IDUSUARIO", nullable = false)
    private Usuario usuario;

    @NotNull(message = "El rol es obligatorio")
    @ManyToOne
    @JoinColumn(name = "IDROL", nullable = false)
    private Rol rol;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UsuarioRol)) return false;
        UsuarioRol that = (UsuarioRol) o;
        return Objects.equals(idUsuarioRol, that.idUsuarioRol);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
