package cl.carrito.inventario_service.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "recetas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Receta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_receta")
    private Long idReceta;

    @Column(name = "id_producto")
    private Long idProducto;

    @Column(name = "id_ingrediente")
    private Long idIngrediente;

    @Column(name = "cantidad_necesaria")
    private Double cantidadNecesaria;

    @Column(name = "es_opcional")
    private Boolean esOpcional;
}