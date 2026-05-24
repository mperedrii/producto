package io.github.mperedrii;

public class Producto {
    private String nombre;
    private int stock;
    private String categoria;

    public Producto(String nombre, int stock, String categoria) {
        this.nombre = nombre;
        this.stock = stock;
        this.categoria = categoria;
    }

    public boolean validarNombre() {
        if (nombre == null) return false;
        return nombre.length() >= 3 && nombre.length() <= 10;
    }

    public boolean validarStock() {
        return stock >= 0;
    }

    public boolean validarCategoria() {
        if (categoria == null) return false;
        return categoria.equals("A") || categoria.equals("B");
    }

    public boolean validarProducto() {
        return validarNombre()
                && validarStock()
                && validarCategoria();
    }
}
