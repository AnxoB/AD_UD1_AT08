package com.accesodatos;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;

public class GestorProductos {
    public void almacenarJson(ArrayList<Producto> productos) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder = gsonBuilder.setPrettyPrinting();
        Gson gson = gsonBuilder.create();

        try (FileWriter writer = new FileWriter("productos.json")) {
            gson.toJson(productos, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void leerJson() {
        try {
            FileReader reader = new FileReader("productos.json");
            JsonArray jsonObject = JsonParser.parseReader(reader).getAsJsonArray();
            System.out.println(jsonObject);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public ArrayList<Producto> leerProductos() {
        Gson gson = new Gson();
        ArrayList<Producto> productos = new ArrayList<>();

        try (FileReader reader = new FileReader("productos.json")) {
            // Leer el JSON como JsonArray
            JsonArray jsonArray = JsonParser.parseReader(reader).getAsJsonArray();

            // Convertir cada elemento del array a Producto
            for (JsonElement elemento : jsonArray) {
                Producto producto = gson.fromJson(elemento, Producto.class);
                productos.add(producto);
            }

        } catch (Exception e) {
            System.err.println("Error al leer el archivo JSON: " + e.getMessage());
        }

        return productos;
    }
}
