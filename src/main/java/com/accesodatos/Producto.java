package com.accesodatos;

import java.util.Arrays;

public class Producto {
    String nombre;
    double prezo;
    boolean disponible;
    String[] categorias;
    int stock;
    String descripcion;
    Proveedor proveedor;

    Producto(String nombre, double prezo, boolean disponible, String[] categorias, int stock, String descripcion,
            Proveedor proveedor) {
        this.nombre = nombre;
        this.prezo = prezo;
        this.disponible = disponible;
        this.categorias = categorias;
        this.stock = stock;
        this.descripcion = descripcion;
        this.proveedor = proveedor;
    }

    @Override
    public String toString() {
        return "Producto [nombre=" + nombre + ", prezo=" + prezo + ", disponible=" + disponible + ", categorias="
                + Arrays.toString(categorias) + ", stock=" + stock + ", descripcion=" + descripcion + ", proveedor="
                + proveedor + "]";
    }

}
