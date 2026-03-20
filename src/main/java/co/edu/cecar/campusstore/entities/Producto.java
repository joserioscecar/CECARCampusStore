package co.edu.cecar.campusstore.entities;

import co.edu.cecar.campusstore.enums.EstadoProducto;
import co.edu.cecar.campusstore.exceptions.ReglaNegocioException;

import java.util.Objects;
import java.util.Random;

public class Producto {

    private final int codigo;
    private String nombre;
    private double precio;
    private int stock;
    private EstadoProducto estado;
    public static final double PRECIO_MINIMO = 500.0;

    public Producto(String nombre, double precio, int stock) {

        if (Objects.isNull(nombre) || nombre.isBlank())
            throw new ReglaNegocioException("El nombre no puede ser nulo ni estar en blanco");

        if (precio <= PRECIO_MINIMO)
            throw new ReglaNegocioException("El precio del producto no puede ser menor a "+PRECIO_MINIMO+" COP");

        if (stock < 0)
            throw new ReglaNegocioException("El stock del producto no puede ser menor que cero");

        this.codigo = new Random().nextInt(900000) + 100000;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.estado = EstadoProducto.DISPONIBLE;
    }

    // Getter y Setter para nombre
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Getter para codigo
    public int getCodigo() {
        return codigo;
    }

    // Getter y Setter para precio
    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {

        if (precio <= PRECIO_MINIMO)
            throw new ReglaNegocioException("El precio del producto " + nombre + " no puede ser menor o igual que cero");

        this.precio = precio;
    }

    // Getter y Setter para stock
    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    // Getter y Setter para estado
    public EstadoProducto getEstado() {
        return estado;
    }

    // Método para descontinuar producto
    public void descontinuar() {
        this.estado = EstadoProducto.DESCONTINUADO;
    }

    // Método para agregar al stock
    public void agregarAlStock(int cantidad) {

        if (cantidad <= 0)
            throw new ReglaNegocioException("La cantidad para agregar al stock del producto " + nombre + " no puede ser menor o igual que cero");

        this.stock += cantidad;

        if (this.stock > 0)
            this.estado = EstadoProducto.DISPONIBLE;
    }

    // Método para remover del stock
    public void removerDelStock(int cantidad) {

        if (cantidad <= 0)
            throw new ReglaNegocioException("La cantidad a remover debe ser mayor que cero");

        if (this.stock < cantidad)
            throw new ReglaNegocioException("La cantidad a remover del stock del producto " + nombre + " no puede ser mayor al stock actual (" + stock + ")");

        this.stock -= cantidad;

        if (this.stock == 0)
            this.estado = EstadoProducto.AGOTADO;
    }
}