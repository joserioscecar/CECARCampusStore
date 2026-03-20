package co.edu.cecar.campusstore.dtos;

import co.edu.cecar.campusstore.enums.EstadoProducto;


public record ProductoResponse(
        String mensaje,
        String nombre,
        double precio,
        int stock,
        EstadoProducto estado
) {
}
