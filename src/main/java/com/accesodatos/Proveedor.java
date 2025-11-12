package com.accesodatos;

public class Proveedor {
    String nombre;
    String telefono;

    Proveedor(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    @Override
    public String toString() {
        return "Proveedor [nombre=" + nombre + "telefono=" + telefono + "]";
    }

}
