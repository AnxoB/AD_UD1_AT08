package com.accesodatos;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        String[] categorias = { "Electronica", "Gaming" };
        Proveedor proveedor1 = new Proveedor("Sony", "222222222");
        Producto producto1 = new Producto("Ps5", 400, false, categorias, 0, "Consolas", proveedor1);
        Producto producto2 = new Producto("Xbox", 500, true, categorias, 1, "Consolas", proveedor1);

        // Crear ArrayList y añadir los productos
        ArrayList<Producto> productos = new ArrayList<>();
        productos.add(producto1);
        productos.add(producto2);
        GestorProductos gestorProductos = new GestorProductos();
        gestorProductos.almacenarJson(productos);
        System.out.println("Lectura del Json");
        gestorProductos.leerJson();
        System.out.println();
        System.out.println("Array list productos almacenados");
        System.out.println(gestorProductos.leerProductos());
    }
}