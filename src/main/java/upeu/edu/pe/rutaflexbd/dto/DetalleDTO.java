package upeu.edu.pe.rutaflexbd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import upeu.edu.pe.rutaflexbd.entity.Servicio;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class DetalleDTO {
    private Long idDetalle;
    private String codEntrega;
    private Double peso;
    private String ruta;
    private Double volumenM3;
    private String almacen;
    private String vhInicio;
    private String vhFinal;
    private String observacionCliente;
    private ServicioDTO servicio;
    private TiendaDTO tienda;
    private EstadoDTO estado;
}