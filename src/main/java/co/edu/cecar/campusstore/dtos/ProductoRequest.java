package co.edu.cecar.campusstore.dtos;

public record ProductoRequest(

        String nombre,
        double precio,
        int stock
) {
}
